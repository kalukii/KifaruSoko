package com.example.kifarusoko

import android.os.Bundle
import android.provider.ContactsContract
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find 3 views
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signin=findViewById<Button>(R.id.signin)

        //set button to listen
        signin.setOnClickListener {
            //specify api
            val api="https://kalukikifaru.alwaysdata.net/api/signin"
            //get data
            val data= RequestParams()
            data.put("email",email.text.toString().trim())
            data.put("password",password.text.toString().trim())
            //post
            val helper= ApiHelper(applicationContext)
            helper.post_login(api,data)

            //the api helper takes data and posts to API
        }
    }
}