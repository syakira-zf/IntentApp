package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {

    lateinit var binding: ActivityThirdBinding

    override fun onCreate(savedInstance: Bundle?) {
        super.onCreate(savedInstance)
        enableEdgeToEdge()

        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(MainActivity.EXTRA_NAME) ?: "-"
        val nim = intent.getStringExtra(MainActivity.EXTRA_NIM) ?: "-"
        val quote = intent.getStringExtra(MainActivity.EXTRA_QUOTE) ?: "-"
        val jurusan = intent.getStringExtra(MainActivity.EXTRA_JURUSAN) ?: "-"

        with(binding){
            txtNama.text = "Nama: $name"
            txtNim.text = "NIM: $nim"
            txtQuote.text = "Quote: $quote"
            txtJurusan.text = "Jurusan: $jurusan"

            btnKembali.setOnClickListener {
                val intent = Intent(this@ThirdActivity, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
        }

    }
}