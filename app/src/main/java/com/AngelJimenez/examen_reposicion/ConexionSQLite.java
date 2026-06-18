package com.AngelJimenez.examen_reposicion;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ConexionSQLite extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "angel_jimenez";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLA_VEHICULOS = "vehiculos";
    public static final String CAMPO_ID = "id";
    public static final String CAMPO_MARCA = "marca";
    public static final String CAMPO_MODELO = "modelo";
    public static final String CAMPO_ANIO = "anio";
    public static final String CAMPO_MOTOR = "num_motor";
    public static final String CAMPO_CHASIS = "num_chasis";
    public static final String CAMPO_FOTO = "foto_uri";

    private static final String CREAR_TABLA_VEHICULOS = "CREATE TABLE " + TABLA_VEHICULOS + " (" +
            CAMPO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            CAMPO_MARCA + " TEXT, " +
            CAMPO_MODELO + " TEXT, " +
            CAMPO_ANIO + " TEXT, " +
            CAMPO_MOTOR + " TEXT, " +
            CAMPO_CHASIS + " TEXT, " +
            CAMPO_FOTO + " TEXT)";

    public ConexionSQLite(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREAR_TABLA_VEHICULOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_VEHICULOS);
        onCreate(db);
    }
}