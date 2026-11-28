package com.dimasxlegit.tools

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.DocumentsContract
import android.provider.Settings
import android.view.Gravity
import android.widget.*
import android.graphics.Color

class MainActivity : Activity() {
    private val folderRequest = 701
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8,8,8)
        window.navigationBarColor = Color.rgb(8,8,8)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(8,8,8))
        }
        fun label(text: String, size: Float = 16f): TextView =
            TextView(this).apply { this.text = text; textSize = size; setTextColor(Color.WHITE); setPadding(0, 10, 0, 10) }
        fun button(text: String, action: () -> Unit) = Button(this).apply {
            this.text = text
            setTextColor(Color.WHITE)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(175, 20, 30)))
            setOnClickListener { action() }
        }

        root.addView(label("DIMAS X LEGIT", 26f))
        root.addView(label("FREE FIRE FLOATING TOOLS  •  ANDROID 11+"))
        status = label("STATUS: SIAP")
        root.addView(status)

        root.addView(button("IZINKAN FLOATING OVERLAY") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            } else startOverlay()
        })
        root.addView(button("MULAI / TUTUP FLOATING MENU") {
            if (Settings.canDrawOverlays(this)) startOverlay()
            else {
                status.text = "STATUS: IZINKAN OVERLAY TERLEBIH DAHULU"
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            }
        })
        root.addView(button("PILIH FOLDER GAME (AKSES YANG DIIZINKAN)") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE)
            startActivityForResult(intent, folderRequest)
        })
        root.addView(label("PENGATURAN LOKAL", 18f))
        root.addView(label("Smooth Touch dan Sensitivity disimpan sebagai catatan konfigurasi aplikasi. Pengaturan ini tidak mengubah kontrol atau file internal Free Fire."))
        root.addView(label("FPS Monitor: aplikasi ini tidak dapat membaca FPS internal Free Fire tanpa dukungan sistem/game."))
        root.addView(label("Crosshair adalah overlay visual sederhana. Gunakan sesuai aturan game."))
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun startOverlay() {
        val intent = Intent(this, OverlayService::class.java)
        startService(intent)
        status.text = "STATUS: FLOATING MENU AKTIF"
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == folderRequest && resultCode == RESULT_OK) {
            val uri = data?.data
            if (uri != null) {
                contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
                getSharedPreferences("dimas", MODE_PRIVATE).edit().putString("game_folder", uri.toString()).apply()
                status.text = "STATUS: FOLDER DIPILIH (AKSES SESUAI IZIN ANDROID)"
            }
        }
    }
}
