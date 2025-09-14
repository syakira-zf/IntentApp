package com.example.intentapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.intentapp.databinding.ActivityMainBinding
import android.content.Intent

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    companion object {
        const val EXTRA_NAME = "data_name"
        const val EXTRA_NIM = "data_nim"
        const val EXTRA_QUOTE = "data_quote"
        const val EXTRA_JURUSAN = "data_jurusan"
    }

    private var name: String = "-"
    private var nim: String = "-"
    private var quote: String = "-"

    private var jurusan: String = "-"

    override fun onCreate(savedInstance: Bundle?) {
        super.onCreate(savedInstance)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("MAINACTIVITY", "onCreate dipanggil")

        val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
                result ->
            val data = result.data
            name = data?.getStringExtra(EXTRA_NAME) ?: name
            nim = data?.getStringExtra(EXTRA_NIM) ?: nim
            quote = data?.getStringExtra(EXTRA_QUOTE) ?: quote
            jurusan = data?.getStringExtra(EXTRA_JURUSAN) ?: jurusan

            binding.txtNama.text = "Nama: ${name}"
            binding.txtNim.text = "NIM: ${nim}"

        }

        with(binding) {
            btnUbah.setOnClickListener {
                val intentToSecond = Intent(this@MainActivity, SecondActivity::class.java)
                intentToSecond.putExtra(EXTRA_NAME, name)
                intentToSecond.putExtra(EXTRA_NIM, nim)
                intentToSecond.putExtra(EXTRA_QUOTE, quote)
                intentToSecond.putExtra(EXTRA_JURUSAN, jurusan)
                launcher.launch(intentToSecond)
            }

            btnDetail.setOnClickListener {
                val intentToThird = Intent(this@MainActivity, ThirdActivity::class.java)
                intentToThird.putExtra(EXTRA_NAME, name)
                intentToThird.putExtra(EXTRA_NIM, nim)
                intentToThird.putExtra(EXTRA_QUOTE, quote)
                intentToThird.putExtra(EXTRA_JURUSAN, jurusan)
                startActivity(intentToThird)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("MAINACTIVITY", "onStart dipanggil")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MAINACTIVITY", "onResume dipanggil")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MAINACTIVITY", "onPause dipanggil")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MAINACTIVITY", "onStop dipanggil")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MAINACTIVITY", "onDestroy dipanggil")
        }
}