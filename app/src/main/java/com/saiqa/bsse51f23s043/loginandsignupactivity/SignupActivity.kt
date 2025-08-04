package com.saiqa.bsse51f23s043.loginandsignupactivity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignupActivity : AppCompatActivity() {
    private lateinit var auth:FirebaseAuth
    private lateinit var databaseReference:DatabaseReference
    private lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val pref=getSharedPreferences("login", MODE_PRIVATE)
        auth=FirebaseAuth.getInstance()
        databaseReference=FirebaseDatabase.getInstance().reference
        val name=findViewById<EditText>(R.id.name)
        val lastname=findViewById<EditText>(R.id.lname)
        val emailtext=findViewById<EditText>(R.id.email)
        val passwordtext=findViewById<EditText>(R.id.password)
        val cpassword=findViewById<EditText>(R.id.con_password)
        val btn=findViewById<Button>(R.id.signup)
        val btnalready=findViewById<TextView>(R.id.btnAlreadyExist)


        btnalready.setOnClickListener{
            startActivity(Intent(this@SignupActivity,LoginActivity::class.java))
        }
        btn.setOnClickListener{
            val fname=name.text.toString()
            val lname=lastname.text.toString()
            val email=emailtext.text.toString()
            val password=passwordtext.text.toString()
            val conpassword=cpassword.text.toString()
            val btn=btn.text.toString()
            if(fname.isEmpty()||lname.isEmpty()||email.isEmpty()||password.isEmpty()||conpassword.isEmpty()||btn.isEmpty())
            {
                Toast.makeText(this,"please fill alla required",Toast.LENGTH_SHORT).show()
            }
            else if(password!=conpassword)
        {
            Toast.makeText(this,"password do not match",Toast.LENGTH_SHORT).show()

            }
            else{

                auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener{
               task->
                if(task.isSuccessful)
                {
                    val userId=auth.currentUser?.uid
                    val userModer=UserModel(fname, lname, email, password, conpassword)
                    databaseReference.child("user").child(userId!!).setValue(userModer).addOnCompleteListener({
                        dbtask->
                            if(dbtask.isSuccessful)
                            {
                                Toast.makeText(this,"sign up successfull",Toast.LENGTH_SHORT).show()
                                val editor=pref.edit()
                                editor.putBoolean("flag",true)
                                editor.apply()
                                startActivity(Intent(this@SignupActivity, HomepageActivity::class.java))
                                finish()
                            }
                        else{
                                Toast.makeText(this,"signUp failed:${dbtask.exception?.message}",Toast.LENGTH_SHORT).show()

                            }

                    })
                }
                }
            }

        }

    }
}