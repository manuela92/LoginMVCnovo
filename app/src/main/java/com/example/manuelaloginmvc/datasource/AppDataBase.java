package com.example.manuelaloginmvc.datasource;

import com.example.manuelaloginmvc.datamodel.UsuarioDataModel;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AppDataBase extends SQLiteOpenHelper {

    SQLiteDatabase db;
    public static final String DB_NAME = "MVC.sqlite";
    public static int version = 1;

    private SQLiteDatabase GetWritableDatabase() {
        return null;
    }


    public AppDataBase(Context context) {
        super(context, DB_NAME, null, version);
        db = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(UsuarioDataModel.criarTabela());
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public boolean insert(String tabela, ContentValues dados) {

        db = GetWritableDatabase();
        boolean retorno = false;

        try {
            retorno = db.insert(tabela, null, dados) > 0;
        } catch (Exception e) {
            e.getMessage();
        }

        return retorno;

    }

    public Boolean checkUserPassword(String username, String password) {

        db = getWritableDatabase();
        boolean retorno = false;
        Cursor cursor = db.rawQuery("SELECT * FROM " + UsuarioDataModel.TABELA + " WHERE username = ? " +
                        "AND password = ?",
                new String[]{username, password});

        return cursor.getCount() > 0;

    }

    public Boolean checkUser(String username) {

        db = getWritableDatabase();
        boolean retorno = false;
        Cursor cursor = db.rawQuery("SELECT * FROM " + UsuarioDataModel.TABELA + " WHERE email = ? ",
                new String[]{username});

        return cursor.getCount() > 0;


    }
}