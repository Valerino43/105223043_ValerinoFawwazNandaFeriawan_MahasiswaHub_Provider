package com.valerinofawwaz.mahasiswahubprovider

import android.net.Uri
import android.provider.BaseColumns

object MahasiswaContract {
    const val AUTHORITY = "com.example.mahasiswaprovider"
    val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/mahasiswa")

    object MahasiswaEntry : BaseColumns {
        const val TABLE_NAME = "mahasiswa"
        const val _ID = BaseColumns._ID
        const val COLUMN_NAMA = "nama"
        const val COLUMN_NIM = "nim"
        const val COLUMN_PRODI = "prodi"
        const val COLUMN_SEMESTER = "semester"
        const val COLUMN_IPK = "ipk"
    }
}
