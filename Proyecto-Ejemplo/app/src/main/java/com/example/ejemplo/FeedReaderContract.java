package com.example.ejemplo;

import android.provider.BaseColumns;

public final class FeedReaderContract {

    // Constructor privado para prevenir que alguien instancie la clase accidentalmente
    private FeedReaderContract() {}

    /* Clase interna que define el contenido de la tabla */
    // Al implementar BaseColumns, tu tabla heredará automáticamente la columna primaria "_id"
    public static class FeedEntry implements BaseColumns {
        public static final String nameTable = "persona";
        public static final String column1 = "nombre";
        public static final String column2 = "apellido";
    }

    public static final String SQL_CREATE_ENTRIES =
            "CREATE TABLE " + FeedEntry.nameTable + " (" +
                    FeedEntry._ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    FeedEntry.column1 + " TEXT," +
                    FeedEntry.column2 + " TEXT)";

    public static final String SQL_DELETE_ENTRIES =
            "DROP TABLE IF EXISTS " + FeedEntry.nameTable;

}
