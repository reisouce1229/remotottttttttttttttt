package com.seu_pacote

import android.content.ContentResolver
import android.provider.MediaStore
import java.io.BufferedReader
import java.io.InputStreamReader

class PhotoCollector {

    fun obterUltimasFotos(contentResolver: ContentResolver, maxPhotos: Int = 50): String {
        val fotosInfo = StringBuilder()
        val uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
        val projection = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DISPLAY_NAME,
            MediaStore.Images.Media.DATE_ADDED
        )

        try {
            contentResolver.query(uri, projection, null, null, "${MediaStore.Images.Media.DATE_ADDED} DESC LIMIT $maxPhotos")?.use { cursor ->
                if (cursor != null && cursor.moveToFirst()) {
                    val idIndex = cursor.getColumnIndex(MediaStore.Images.Media._ID)
                    val nameIndex = cursor.getColumnIndex(MediaStore.Images.Media.DISPLAY_NAME)
                    val dateIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATE_ADDED)

                    do {
                        val nome = cursor.getString(nameIndex)
                        val data = cursor.getString(dateIndex)
                        fotosInfo.append("Foto: $nome ($data)\n")
                    } while (cursor.moveToNext())
                }
            }
        } catch (e: Exception) {
            fotosInfo.append("[Erro Fotos] ${e.message}\n")
        }
        
        return fotosInfo.toString()
    }
}
