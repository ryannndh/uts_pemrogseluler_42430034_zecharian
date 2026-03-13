package com.example.uts_pemrogseluler_42430034_zecharian

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PanelActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panel)

        val tvSapaan = findViewById<TextView>(R.id.tvSapaan)
        val etJumlah = findViewById<EditText>(R.id.etJumlahMahasiswa)
        val etNilai = findViewById<EditText>(R.id.etRataNilai)
        val btnProses = findViewById<Button>(R.id.btnProses)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        val namaDosen = intent.getStringExtra("NAMA_DOSEN")

        tvSapaan.text = "Selamat bertugas, Dosen $namaDosen"

        btnProses.setOnClickListener {

            val jumlah = etJumlah.text.toString().toInt()
            val nilai = etNilai.text.toString().toInt()

            var status = ""

            // IF ELSE
            status = if (nilai >= 80) {
                "Sangat Baik"
            } else if (nilai >= 60) {
                "Cukup"
            } else {
                "Kurang"
            }

            // FOR LOOP
            var daftar = ""

            for (i in 1..jumlah) {

                daftar += "Mahasiswa $i : ______ \n"

            }

            tvHasil.text = "Status Kelas : $status\n\nDaftar Absen:\n$daftar"

        }

    }
}