package com.example.tugas4

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.tugas4.databinding.ActivityInputBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class InputActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInputBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInputBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSimpan.setOnClickListener {
            val judul = binding.etJudul.text.toString().trim()
            val deskripsi = binding.etDeskripsi.text.toString().trim()

            if (judul.isEmpty()) {
                binding.etJudul.error = "Judul tidak boleh kosong"
                return@setOnClickListener
            }
            if (deskripsi.isEmpty()) {
                binding.etDeskripsi.error = "Deskripsi tidak boleh kosong"
                return@setOnClickListener
            }

            val dateFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
            val tanggal = dateFormat.format(Date())

            viewModel.insertCatatan(judul, deskripsi, tanggal)
            Toast.makeText(this, "Catatan berhasil disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.btnLihat.setOnClickListener {
            finish()
        }
    }
}