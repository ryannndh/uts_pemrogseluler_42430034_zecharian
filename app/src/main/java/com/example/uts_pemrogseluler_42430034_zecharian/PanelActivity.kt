package com.example.uts_pemrogseluler_42430034_zecharian

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PanelActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panel)

        val btnData = findViewById<Button>(R.id.btnData)
        val btnGrafik = findViewById<Button>(R.id.btnGrafik)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Tombol Data
        btnData.setOnClickListener {
            Toast.makeText(this, "Menu Data Mahasiswa", Toast.LENGTH_SHORT).show()
        }

        // Tombol Grafik
        btnGrafik.setOnClickListener {
            Toast.makeText(this, "Menu Grafik Data", Toast.LENGTH_SHORT).show()
        }

        // Tombol Logout
        btnLogout.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}