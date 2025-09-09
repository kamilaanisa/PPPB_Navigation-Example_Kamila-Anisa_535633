package com.example.navigationexample

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navigationexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    //bikin parameter banding
    private lateinit var binding: ActivityMainBinding

    private val launcherToThirdActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
            result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data
            val nama = data?.getStringExtra("new_name")

            binding.txtHello.text = "Update Main Activity ${nama}"
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        //agar ui muncul
        //set content dengan binding.root
        setContentView(binding.root)

        //untuk handle ui interaction & render data
        with(binding){
            txtHello.text = "Selamat Datang"

            btnNext.setOnClickListener {
                var intentToSecondActivity = Intent(this@MainActivity, SecondActivity::class.java)

                intentToSecondActivity.putExtra("name","Kamila Anisa")

                startActivity(intentToSecondActivity)
            }

            btnToThird.setOnClickListener {
                val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)

                launcherToThirdActivity.launch(intentToThirdActivity)
            }

        }
    }
}