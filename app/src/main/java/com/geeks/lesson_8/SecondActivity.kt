package com.geeks.lesson_8


import com.geeks.lesson_8.R
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.geeks.lesson_8.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    var binding: ActivitySecondBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(getLayoutInflater())
        setContentView(binding!!.root)
        this.enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding!!.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding!!.arrow.setOnClickListener({ v ->
            val intent2 = Intent(this@SecondActivity, MainActivity::class.java)
            startActivity(intent2)
        })
        binding!!.btnLogin2.setOnClickListener {
            val intent = Intent(this, ThirdActivity::class.java)
            startActivity(intent)


            binding!!.btnLogin2.setOnClickListener {
                Log.d("ololo", "Button clicked")
                val intent = Intent(this, ThirdActivity::class.java)
                startActivity(intent)
            }

        }

    }

}