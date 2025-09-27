package com.example.todolist

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
   private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
       val bundle = intent.extras

        var todolist = mutableListOf<ToDo>(
            ToDo(bundle?.getString("Task").toString())
        )

        val adapter = ToDoAdapter(this,todolist)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.button.setOnClickListener {
            val text = binding.editTextText.text.toString()
            if(text.trim().isEmpty()){
                Toast.makeText(this, "Can't Add Empty task", Toast.LENGTH_SHORT).show()
            }else{
                val item =ToDo(text)
                todolist.add(item)
                adapter.notifyItemChanged(todolist.lastIndex)
                binding.editTextText.text.clear()
            }
        }



    }
}