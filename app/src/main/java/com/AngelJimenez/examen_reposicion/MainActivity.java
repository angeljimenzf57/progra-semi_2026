package com.AngelJimenez.examen_reposicion;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etMarca, etModelo, etAnio, etMotor, etChasis;
    private ImageView imgVehiculo;
    private Button btnSeleccionarFoto, btnGuardar, btnVerLista;
    private Uri fotoUri = null;
    private static final int PICK_IMAGE_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etMarca = findViewById(R.id.etMarca);
        etModelo = findViewById(R.id.etModelo);
        etAnio = findViewById(R.id.etAnio);
        etMotor = findViewById(R.id.etMotor);
        etChasis = findViewById(R.id.etChasis);
        imgVehiculo = findViewById(R.id.imgVehiculo);
        btnSeleccionarFoto = findViewById(R.id.btnSeleccionarFoto);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerLista = findViewById(R.id.btnVerLista);

        btnSeleccionarFoto.setOnClickListener(v -> abrirGaleria());
        btnGuardar.setOnClickListener(v -> registrarVehiculo());
        btnVerLista.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListaVehiclesActivity.class);
            startActivity(intent);
        });
    }

    private void abrirGaleria() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            fotoUri = data.getData();
            imgVehiculo.setImageURI(fotoUri);
        }
    }

    private void registrarVehiculo() {
        String marca = etMarca.getText().toString().trim();
        String modelo = etModelo.getText().toString().trim();
        String anio = etAnio.getText().toString().trim();
        String motor = etMotor.getText().toString().trim();
        String chasis = etChasis.getText().toString().trim();
        String uriStr = (fotoUri != null) ? fotoUri.toString() : "";

        if (marca.isEmpty() || modelo.isEmpty() || anio.isEmpty() || motor.isEmpty() || chasis.isEmpty()) {
            // Corregido: Se cambió el addObject erróneo por el método estándar makeText
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        ConexionSQLite conn = new ConexionSQLite(this);
        SQLiteDatabase db = conn.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(ConexionSQLite.CAMPO_MARCA, marca);
        values.put(ConexionSQLite.CAMPO_MODELO, modelo);
        values.put(ConexionSQLite.CAMPO_ANIO, anio);
        values.put(ConexionSQLite.CAMPO_MOTOR, motor);
        values.put(ConexionSQLite.CAMPO_CHASIS, chasis);
        values.put(ConexionSQLite.CAMPO_FOTO, uriStr);

        long idResultado = db.insert(ConexionSQLite.TABLA_VEHICULOS, null, values);

        if (idResultado != -1) {
            Toast.makeText(this, "Vehículo registrado con éxito", Toast.LENGTH_SHORT).show();
            limpiarCampos();
        } else {
            Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show();
        }
        db.close();
    }

    private void limpiarCampos() {
        etMarca.setText("");
        etModelo.setText("");
        etAnio.setText("");
        etMotor.setText("");
        etChasis.setText("");
        // Corregido: Se quitó la línea rota de SQLite y se asignó el icono de cámara por defecto
        imgVehiculo.setImageResource(android.R.drawable.ic_menu_camera);
        fotoUri = null;
    }
}