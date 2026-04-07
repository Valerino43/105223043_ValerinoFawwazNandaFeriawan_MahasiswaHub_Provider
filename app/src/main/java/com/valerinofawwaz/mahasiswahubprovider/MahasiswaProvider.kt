package com.valerinofawwaz.mahasiswahubprovider

import android.content.ContentProvider
import android.content.ContentUris
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.net.Uri
import com.valerinofawwaz.mahasiswahubprovider.MahasiswaContract.AUTHORITY
import com.valerinofawwaz.mahasiswahubprovider.MahasiswaContract.MahasiswaEntry

class MahasiswaProvider : ContentProvider() {

    private lateinit var dbHelper: MahasiswaDbHelper

    companion object {
        private const val MAHASISWA = 100
        private const val MAHASISWA_ID = 101

        private val sUriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "mahasiswa", MAHASISWA)
            addURI(AUTHORITY, "mahasiswa/#", MAHASISWA_ID)
        }
    }

    override fun onCreate(): Boolean {
        dbHelper = MahasiswaDbHelper(context!!)
        return true
    }

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {
        val db = dbHelper.readableDatabase
        val cursor: Cursor
        val match = sUriMatcher.match(uri)

        when (match) {
            MAHASISWA -> {
                cursor = db.query(
                    MahasiswaEntry.TABLE_NAME,
                    projection,
                    selection,
                    selectionArgs,
                    null,
                    null,
                    sortOrder
                )
            }
            MAHASISWA_ID -> {
                val id = ContentUris.parseId(uri)
                val mSelection = "${MahasiswaEntry._ID}=?"
                val mSelectionArgs = arrayOf(id.toString())
                cursor = db.query(
                    MahasiswaEntry.TABLE_NAME,
                    projection,
                    mSelection,
                    mSelectionArgs,
                    null,
                    null,
                    sortOrder
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }

        cursor.setNotificationUri(context?.contentResolver, uri)
        return cursor
    }

    override fun getType(uri: Uri): String? {
        val match = sUriMatcher.match(uri)
        return when (match) {
            MAHASISWA -> "vnd.android.cursor.dir/$AUTHORITY.mahasiswa"
            MAHASISWA_ID -> "vnd.android.cursor.item/$AUTHORITY.mahasiswa"
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val match = sUriMatcher.match(uri)
        if (match != MAHASISWA) {
            throw IllegalArgumentException("Insertion is not supported for $uri")
        }

        val db = dbHelper.writableDatabase
        val id = db.insert(MahasiswaEntry.TABLE_NAME, null, values)

        if (id == -1L) {
            return null
        }

        context?.contentResolver?.notifyChange(uri, null)
        return ContentUris.withAppendedId(uri, id)
    }

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int {
        val db = dbHelper.writableDatabase
        val match = sUriMatcher.match(uri)
        val rowsDeleted: Int

        when (match) {
            MAHASISWA -> {
                rowsDeleted = db.delete(MahasiswaEntry.TABLE_NAME, selection, selectionArgs)
            }
            MAHASISWA_ID -> {
                val id = ContentUris.parseId(uri)
                val mSelection = "${MahasiswaEntry._ID}=?"
                val mSelectionArgs = arrayOf(id.toString())
                rowsDeleted = db.delete(MahasiswaEntry.TABLE_NAME, mSelection, mSelectionArgs)
            }
            else -> throw IllegalArgumentException("Deletion is not supported for $uri")
        }

        if (rowsDeleted != 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        return rowsDeleted
    }

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        val db = dbHelper.writableDatabase
        val match = sUriMatcher.match(uri)
        val rowsUpdated: Int

        when (match) {
            MAHASISWA -> {
                rowsUpdated = db.update(MahasiswaEntry.TABLE_NAME, values, selection, selectionArgs)
            }
            MAHASISWA_ID -> {
                val id = ContentUris.parseId(uri)
                val mSelection = "${MahasiswaEntry._ID}=?"
                val mSelectionArgs = arrayOf(id.toString())
                rowsUpdated = db.update(MahasiswaEntry.TABLE_NAME, values, mSelection, mSelectionArgs)
            }
            else -> throw IllegalArgumentException("Update is not supported for $uri")
        }

        if (rowsUpdated != 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        return rowsUpdated
    }
}
