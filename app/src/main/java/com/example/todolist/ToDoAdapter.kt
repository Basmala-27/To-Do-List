package com.example.todolist

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import androidx.recyclerview.widget.RecyclerView
import android.view.ViewGroup
import com.example.todolist.databinding.ItemBinding

@Suppress("DEPRECATION")
class ToDoAdapter(val context: Context, var todo : MutableList <ToDo>) : RecyclerView.Adapter<ToDoAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: ItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
       val binding = ItemBinding.inflate(LayoutInflater.from(parent.context) , parent ,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = todo[position]

        holder.binding.apply {
            cbDone.setOnCheckedChangeListener(null)

            tvText.text = todo[position].title
            cbDone.isChecked = todo[position].checked
            cbDone.setOnCheckedChangeListener { _, isChecked ->
                val pos = holder.adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    todo.removeAt(pos)
                    notifyItemRemoved(pos)

                    holder.itemView.post {
                        if (todo.isEmpty()) {
                            val intent = Intent(context, emptylist::class.java)
                            context.startActivity(intent)
                        }

                    }

                }
            }


        }
    }
    override fun getItemCount(): Int {
        return todo.size
    }
}
