package com.seu_pacote

import android.content.ContentResolver
import android.database.Cursor
import android.net.Uri
import java.io.BufferedReader
import java.io.InputStreamReader

class WhatsAppCollector {

    fun obterMensagensWhatsApp(contentResolver: ContentResolver): String {
        val mensagens = StringBuilder()
        
        // Uri padrão do WhatsApp no Android
        val uriConversations = Uri.parse("content://com.whatsapp.provider.message_provider/conversations")
        val uriMessages = Uri.parse("content://com.whatsapp.provider.message_provider/messages")

        try {
            contentResolver.query(uriMessages, null, null, null, null)?.use { cursor ->
                if (cursor != null && cursor.moveToFirst()) {
                    val keyRemoteIdIndex = cursor.getColumnIndexOrThrow("key_remote_jid")
                    val textDataIndex = cursor.getColumnIndexOrThrow("data")
                    val timestampIndex = cursor.getColumnIndexOrThrow("timestamp")
                    
                    do {
                        val numero = cursor.getString(keyRemoteIdIndex)
                        val mensagem = cursor.getString(textDataIndex)
                        val data = cursor.getLong(timestampIndex)
                        
                        mensagens.append("[WhatsApp] $numero ($data): $mensagem\n")
                    } while (cursor.moveToNext())
                }
            }
        } catch (e: Exception) {
            mensagens.append("[Erro WhatsApp] ${e.message}\n")
        }
        
        return mensagens.toString()
    }
}
