package com.example.navigationexample

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navigationexample.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    //bikin variable binding
    private lateinit var binding: ActivitySecondBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //assign binding
        binding = ActivitySecondBinding.inflate(layoutInflater)

        // set content view dengan binding root
        setContentView(binding.root)

        var name = intent.getStringExtra("name")

        with(binding){
            //lakukan interaksi data dengan ui
            txtHello2.text = "Second Activity, ${name}"
        }

    }
}