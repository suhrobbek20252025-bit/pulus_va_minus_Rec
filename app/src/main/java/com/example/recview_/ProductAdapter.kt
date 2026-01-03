package com.example.recview_

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val list: MutableList<Product>,
    private val onCountChange: (List<Product>) -> Unit
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.txtName)
        val count: TextView = itemView.findViewById(R.id.txtCount)
        val plus: Button = itemView.findViewById(R.id.btnPlus)
        val minus: Button = itemView.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = list[position]

        holder.name.text = item.name
        holder.count.text = item.count.toString()

        holder.plus.setOnClickListener {
            item.count++
            holder.count.text = item.count.toString()
            onCountChange(list)
        }

        holder.minus.setOnClickListener {
            if (item.count > 0) {
                item.count--
                holder.count.text = item.count.toString()
                onCountChange(list)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}
