package com.example.kalkulatordiskon

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etHargaAsli = findViewById<EditText>(R.id.etHargaAsli)
        val etDiskon = findViewById<EditText>(R.id.etDiskon)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {
            val hargaAsli = etHargaAsli.text.toString().toDoubleOrNull()
            val diskon = etDiskon.text.toString().toDoubleOrNull()

            if (hargaAsli != null && diskon != null) {
                val hargaAkhir = hargaAsli - (hargaAsli * diskon / 100)
                tvHasil.text = "Harga setelah diskon: Rp ${"%.2f".format(hargaAkhir)}"
            } else {
                tvHasil.text = "Masukkan angka yang valid!"
            }
        }
    }
}