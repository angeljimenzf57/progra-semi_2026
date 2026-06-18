package com.AngelJimenez.examen_reposicion;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;

public class VehiculoAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<HashMap<String, String>> listaVehiculos;

    public VehiculoAdapter(Context context, ArrayList<HashMap<String, String>> listaVehiculos) {
        this.context = context;
        this.listaVehiculos = listaVehiculos;
    }

    @Override
    public int getCount() { return listaVehiculos.size(); }

    @Override
    public Object getItem(int position) { return listaVehiculos.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_vehiculo, parent, false);
        }

        ImageView imgVehiculo = convertView.findViewById(R.id.imgItemVehiculo);
        TextView txtTitulo = convertView.findViewById(R.id.txtItemTitulo);
        TextView txtAnio = convertView.findViewById(R.id.txtItemAnio);
        TextView txtDetalles = convertView.findViewById(R.id.txtItemDetalles);

        HashMap<String, String> vehiculo = listaVehiculos.get(position);

        txtTitulo.setText(vehiculo.get("marca") + " " + vehiculo.get("modelo"));
        txtAnio.setText("Año: " + vehiculo.get("anio"));
        txtDetalles.setText("Motor: " + vehiculo.get("motor") + " | Chasis: " + vehiculo.get("chasis"));

        String uriStr = vehiculo.get("foto");
        if (uriStr != null && !uriStr.isEmpty()) {
            imgVehiculo.setImageURI(Uri.parse(uriStr));
        } else {
            imgVehiculo.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        return convertView;
    }
}
