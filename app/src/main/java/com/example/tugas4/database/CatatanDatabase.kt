package com.example.tugas4.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.tugas4.data.Catatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CatatanDatabase(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "catatan_db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "catatan"
        private const val COLUMN_ID = "id"
        private const val COLUMN_JUDUL = "judul"
        private const val COLUMN_DESKRIPSI = "deskripsi"
        private const val COLUMN_TANGGAL = "tanggal"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val query = "CREATE TABLE $TABLE_NAME ($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, $COLUMN_JUDUL TEXT, $COLUMN_DESKRIPSI TEXT, $COLUMN_TANGGAL TEXT)"
        db.execSQL(query)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    suspend fun insertCatatan(judul: String, deskripsi: String, tanggal: String): Long = withContext(Dispatchers.IO) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_JUDUL, judul)
            put(COLUMN_DESKRIPSI, deskripsi)
            put(COLUMN_TANGGAL, tanggal)
        }
        db.insert(TABLE_NAME, null, values)
    }

    suspend fun getAllCatatan(): List<Catatan> = withContext(Dispatchers.IO) {
        val catatanList = mutableListOf<Catatan>()
        val db = readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COLUMN_ID DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID))
                val judul = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JUDUL))
                val deskripsi = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESKRIPSI))
                val tanggal = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TANGGAL))
                catatanList.add(Catatan(id, judul, deskripsi, tanggal))
            } while (cursor.moveToNext())
        }
        cursor.close()
        catatanList
    }

    suspend fun deleteCatatan(id: Long) = withContext(Dispatchers.IO) {
        val db = writableDatabase
        db.delete(TABLE_NAME, "$COLUMN_ID = ?", arrayOf(id.toString()))
    }
}