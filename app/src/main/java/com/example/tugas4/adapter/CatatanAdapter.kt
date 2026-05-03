package com.example.tugas4.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.tugas4.R
import com.example.tugas4.data.Catatan

class CatatanAdapter : ListAdapter<Catatan, CatatanAdapter.CatatanViewHolder>(CatatanDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatatanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catatan, parent, false)
        return CatatanViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatatanViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CatatanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        private val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsi)
        private val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)

        fun bind(catatan: Catatan) {
            tvJudul.text = catatan.judul
            tvDeskripsi.text = catatan.deskripsi
            tvTanggal.text = catatan.tanggal
        }
    }

    class CatatanDiffCallback : DiffUtil.ItemCallback<Catatan>() {
        override fun areItemsTheSame(oldItem: Catatan, newItem: Catatan): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Catatan, newItem: Catatan): Boolean {
            return oldItem == newItem
        }
    }
}