package com.example.finals_activity3pineda


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val lastname =findViewById<EditText>(R.id.ET_Lastname)
        val firstname =findViewById<EditText>(R.id.ET_FirstName)
        val middlename =findViewById<EditText>(R.id.ET_MiddleName)
        val username =findViewById<EditText>(R.id.ET_Username)
        val password =findViewById<EditText>(R.id.ET_Password)
        val signup = findViewById<Button>(R.id.BTN_SignUpConfirm)
        val cancel = findViewById<Button>(R.id.BTN_CancelSignUp)
        val login = findViewById<TextView>(R.id.TV_Register)

        signup.setOnClickListener {
            val user = username.text.toString()
            val pass = password.text.toString()
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("username", user)
            intent.putExtra("password", pass)
            startActivity(intent)
        }

        cancel.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        login.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}