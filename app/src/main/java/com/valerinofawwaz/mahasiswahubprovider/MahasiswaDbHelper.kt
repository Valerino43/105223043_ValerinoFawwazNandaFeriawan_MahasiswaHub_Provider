package com.valerinofawwaz.mahasiswahubprovider

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.valerinofawwaz.mahasiswahubprovider.MahasiswaContract.MahasiswaEntry

class MahasiswaDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        val SQL_CREATE_MAHASISWA_TABLE = "CREATE TABLE ${MahasiswaEntry.TABLE_NAME} (" +
                "${MahasiswaEntry._ID} INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "${MahasiswaEntry.COLUMN_NAMA} TEXT NOT NULL, " +
                "${MahasiswaEntry.COLUMN_NIM} TEXT NOT NULL, " +
                "${MahasiswaEntry.COLUMN_PRODI} TEXT NOT NULL, " +
                "${MahasiswaEntry.COLUMN_SEMESTER} INTEGER NOT NULL, " +
                "${MahasiswaEntry.COLUMN_IPK} REAL NOT NULL);"
        db.execSQL(SQL_CREATE_MAHASISWA_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${MahasiswaEntry.TABLE_NAME}")
        onCreate(db)
    }

    companion object {
        private const val DATABASE_NAME = "mahasiswa.db"
        private const val DATABASE_VERSION = 1
    }
}
