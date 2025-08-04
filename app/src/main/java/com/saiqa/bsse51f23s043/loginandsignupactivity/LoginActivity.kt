package com.saiqa.bsse51f23s043.loginandsignupactivity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var databaseReference: DatabaseReference
    private lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        auth=FirebaseAuth.getInstance()
        databaseReference=FirebaseDatabase.getInstance().reference
        val pref=getSharedPreferences("login", MODE_PRIVATE)
        val  emailtext=findViewById<EditText>(R.id.email)
        val passwordtext=findViewById<EditText>(R.id.password)
        val btn=findViewById<Button>(R.id.login)
        btn.setOnClickListener{
        val email=emailtext.text.toString()
            val password=passwordtext.text.toString()
            if(email.isEmpty()||password.isEmpty())
            {
                Toast.makeText(this,"please fiil above",Toast.LENGTH_SHORT).show()
            }
            else{
                auth.signInWithEmailAndPassword(email,password).addOnCompleteListener({
                    task->
                    if(task.isSuccessful)
                    {
                        val editor = pref.edit()
                        editor.putBoolean("flag", true)
                        editor.apply()
                        Toast.makeText(this,"Login successful",Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@LoginActivity,HomepageActivity::class.java) )
                    }
                    else{
                        Toast.makeText(this,"login failed:${task.exception?.message}",Toast.LENGTH_SHORT).show()
                    }


                })
            }
        }
    }
}