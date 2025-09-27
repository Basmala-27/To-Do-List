package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.todolist.databinding.ActivityEmptylistBinding
import com.example.todolist.databinding.ActivityMainBinding

class emptylist : AppCompatActivity() {


    private lateinit var binding: ActivityEmptylistBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEmptylistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            val task = binding.editTextText.text.toString()

            if (task.trim().isEmpty()) {
                Toast.makeText(this, "Can't add empty task", Toast.LENGTH_SHORT).show()
            } else {

                Toast.makeText(this, "task added", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, MainActivity::class.java)
                val bundle = Bundle().apply {
                    putString("Task", task)
                }
                intent.putExtras(bundle)
                startActivity(intent)
                binding.editTextText.text.clear()
            }
        }


    }
}


