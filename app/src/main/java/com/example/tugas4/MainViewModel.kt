package com.example.tugas4

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.tugas4.data.Catatan
import com.example.tugas4.database.CatatanDatabase
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = CatatanDatabase(application)

    private val _allCatatan = MutableLiveData<List<Catatan>>()
    val allCatatan: LiveData<List<Catatan>> = _allCatatan

    init {
        loadCatatan()
    }

    private fun loadCatatan() {
        viewModelScope.launch {
            _allCatatan.value = database.getAllCatatan()
        }
    }

    fun insertCatatan(judul: String, deskripsi: String, tanggal: String) {
        viewModelScope.launch {
            database.insertCatatan(judul, deskripsi, tanggal)
            loadCatatan()
        }
    }

    fun deleteCatatan(id: Long) {
        viewModelScope.launch {
            database.deleteCatatan(id)
            loadCatatan()
        }
    }

    fun refresh() {
        loadCatatan()
    }
}