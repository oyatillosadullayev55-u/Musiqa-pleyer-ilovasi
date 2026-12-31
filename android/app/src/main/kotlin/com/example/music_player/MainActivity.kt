package com.example.music_player

import android.content.ContentUris
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import java.util.concurrent.Executors

class MainActivity : FlutterActivity() {
    private val worker = Executors.newSingleThreadExecutor()
    private val collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "music/library")
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "sdk" -> result.success(Build.VERSION.SDK_INT)
                    "songs" -> worker.execute {
                        try {
                            val rows = querySongs()
                            runOnUiThread { if (!isDestroyed) result.success(rows) }
                        } catch (e: Exception) {
                            runOnUiThread {
                                if (!isDestroyed) result.error("catalog", "Cannot read audio", null)
                            }
                        }
                    }
                    "share" -> try {
                        val uri = Uri.parse(call.arguments as String)
                        require(ContentUris.withAppendedId(collection, ContentUris.parseId(uri)) == uri)
                        val send = Intent(Intent.ACTION_SEND).apply {
                            type = contentResolver.getType(uri) ?: "audio/*"
                            putExtra(Intent.EXTRA_STREAM, uri)
                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        startActivity(Intent.createChooser(send, "Ulashish"))
                        result.success(null)
                    } catch (e: Exception) {
                        result.error("share", "Cannot share audio", null)
                    }
                    else -> result.notImplemented()
                }
            }
    }

    private fun querySongs(): List<Map<String, String>> {
        val rows = ArrayList<Map<String, String>>()
        val columns = arrayOf(MediaStore.Audio.Media._ID, MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST, MediaStore.Audio.Media.ALBUM,
            MediaStore.Audio.Media.DISPLAY_NAME)
        val filter = "${MediaStore.Audio.Media.IS_MUSIC} != 0"
        val cursor = contentResolver.query(collection, columns, filter, null,
            "${MediaStore.Audio.Media.TITLE} COLLATE NOCASE ASC") ?: error("MediaStore unavailable")
        cursor.use {
            while (it.moveToNext() && !Thread.currentThread().isInterrupted) {
                val uri = ContentUris.withAppendedId(collection, it.getLong(0))
                val title = it.getString(1).orEmpty().ifBlank { it.getString(4) ?: "Audio" }
                val artist = listOfNotNull(it.getString(2), it.getString(3))
                    .filter { name -> name.isNotBlank() && name != "<unknown>" }
                    .distinct().joinToString(" · ")
                rows.add(mapOf("path" to uri.toString(), "title" to title,
                    "folder" to artist.ifBlank { "Telefon" }))
            }
        }
        return rows
    }

    override fun onDestroy() {
        worker.shutdownNow()
        super.onDestroy()
    }
}
