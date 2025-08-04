package com.saiqa.bsse51f23s043.loginandsignupactivity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {
private lateinit var sharedPreferences: SharedPreferences
private lateinit var auth:FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Handler(Looper.getMainLooper()).postDelayed(Runnable {
            val pref=getSharedPreferences("login", MODE_PRIVATE)
            val check=pref.getBoolean("flag",false)
//val firebaseAuth=FirebaseAuth.getInstance()
//            firebaseAuth.currentUser!=null

            if(check){
                val intent=Intent(this@MainActivity,HomepageActivity::class.java)
                startActivity(intent)

            }
            else{
                val intent=Intent(this@MainActivity,SignupActivity::class.java)
                startActivity(intent)
            }
            finish()


        },3000)
    }
}