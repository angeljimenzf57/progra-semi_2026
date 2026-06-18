package com.AngelJimenez.examen_reposicion;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;

public class ListaVehiclesActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<HashMap<String, String>> listaVehiculos;
    private VehiculoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_vehicles);

        listView = findViewById(R.id.listViewVehiculos);
        listaVehiculos = new ArrayList<>();

        cargarDatos();

        adapter = new VehiculoAdapter(this, listaVehiculos);
        listView.setAdapter(adapter);
    }

    private void cargarDatos() {
        ConexionSQLite conn = new ConexionSQLite(this);
        SQLiteDatabase db = conn.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + ConexionSQLite.TABLA_VEHICULOS, null);

        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> map = new HashMap<>();
                map.put("marca", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_MARCA)));
                map.put("modelo", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_MODELO)));
                map.put("anio", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_ANIO)));
                map.put("motor", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_MOTOR)));
                map.put("chasis", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_CHASIS)));
                map.put("foto", cursor.getString(cursor.getColumnIndexOrThrow(ConexionSQLite.CAMPO_FOTO)));
                listaVehiculos.add(map);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
    }
}
