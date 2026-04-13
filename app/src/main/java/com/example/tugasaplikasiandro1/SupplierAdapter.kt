package com.example.tugasaplikasiandro1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SupplierAdapter(private val supplierList: List<Supplier>) :
    RecyclerView.Adapter<SupplierAdapter.SupplierViewHolder>() {

    class SupplierViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvSupplierName)
        val tvContact: TextView = view.findViewById(R.id.tvSupplierContact)
        val tvAddress: TextView = view.findViewById(R.id.tvSupplierAddress)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SupplierViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_supplier, parent, false)
        return SupplierViewHolder(view)
    }

    override fun onBindViewHolder(holder: SupplierViewHolder, position: Int) {
        val supplier = supplierList[position]
        holder.tvName.text = supplier.name
        holder.tvContact.text = supplier.contact
        holder.tvAddress.text = supplier.address
    }

    override fun getItemCount(): Int = supplierList.size
}
