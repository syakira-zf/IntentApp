package com.example.intentapp

import android.app.Activity
import com.example.intentapp.databinding.ActivitySecondBinding
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity


class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding){
            btnSimpan.setOnClickListener {
                val resultIntent = Intent()
                resultIntent.putExtra(MainActivity.EXTRA_NAME, editNama.text.toString())
                resultIntent.putExtra(MainActivity.EXTRA_NIM, editNim.text.toString())
                resultIntent.putExtra(MainActivity.EXTRA_QUOTE, editQuote.text.toString())
                resultIntent.putExtra(MainActivity.EXTRA_JURUSAN, editJurusan.text.toString())
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
                                        }
    }
}