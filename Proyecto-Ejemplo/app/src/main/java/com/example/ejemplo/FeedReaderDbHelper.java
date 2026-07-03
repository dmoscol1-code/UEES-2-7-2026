package com.example.ejemplo;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.ejemplo.FeedReaderContract.FeedEntry;
import android.provider.BaseColumns;

public class FeedReaderDbHelper extends SQLiteOpenHelper {

    // 2. Constantes para la gestión de la Base de Datos
    public static final int DATABASE_VERSION = 1;
    public static final String DATABASE_NAME = "Ejemplo.db";

    // Sentencias SQL en variables de texto para mantener orden
    /*
    *
    * */

    // 3. Constructor
    public FeedReaderDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // 4. Crear la Base de Datos por primera vez
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(FeedReaderContract.SQL_CREATE_ENTRIES);
    }

    // 5. Gestionar la actualización de la Base de Datos (cuando cambia DATABASE_VERSION)
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // En este ejemplo simple, descartamos los datos anteriores y recreamos la tabla
        db.execSQL(FeedReaderContract.SQL_DELETE_ENTRIES);
        onCreate(db);
    }

    @Override
    public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onUpgrade(db, oldVersion, newVersion);
    }
}
