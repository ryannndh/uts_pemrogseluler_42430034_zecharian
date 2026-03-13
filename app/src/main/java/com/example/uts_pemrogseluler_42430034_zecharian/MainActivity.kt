package com.example.uts_pemrogseluler_42430034_zecharian

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val namaDosen = findViewById<EditText>(R.id.etNamaDosen)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        btnMasuk.setOnClickListener {

            val intent = Intent(this, PanelActivity::class.java)

            intent.putExtra("NAMA_DOSEN", namaDosen.text.toString())

            startActivity(intent)

        }
    }
}