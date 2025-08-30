package com.example.foodwaves

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.foodwaves.databinding.ActivityStartBinding

class Start_Activity : AppCompatActivity() {
    private  val binding: ActivityStartBinding by lazy {
        ActivityStartBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.nextbutton.setOnClickListener {
            val intent= Intent(this, Login::class.java)
            startActivity(intent)
        }


    }
}