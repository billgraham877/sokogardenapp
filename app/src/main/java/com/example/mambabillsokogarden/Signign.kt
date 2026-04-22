package com.example.mambabillsokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signign : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signign)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signignbutton=findViewById<Button>(R.id.signin)

      signignbutton.setOnClickListener {
//          initialize api helper
                val helper=ApiHelper(applicationContext)

//                prepare your data
                val data= RequestParams()
                data.put("email",email.text.toString())
                data.put("password",password.text.toString())

          val api="https://mambabill.alwaysdata.net/api/signin"

          helper.post_login(api,data)





          val intent= Intent(this, signignbutton::class.java)
          startActivity(intent)
      }

    }
}