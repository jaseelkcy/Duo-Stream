package com.example.myvideocallapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.zegocloud.uikit.prebuilt.call.ZegoUIKitPrebuiltCallService
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationConfig

class MockLogin : AppCompatActivity() {

    lateinit var usernameInput : EditText
    lateinit var loginBtn : Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mock_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        usernameInput = findViewById(R.id.username_input)
        loginBtn = findViewById(R.id.login_btn)
        loginBtn.setOnClickListener {
            val userName = usernameInput.text.toString()
            if(userName.isEmpty()){
                Toast.makeText(this,"Please enter user name", Toast.LENGTH_SHORT).show()
            }
            else {
                val config = ZegoUIKitPrebuiltCallInvitationConfig()
                ZegoUIKitPrebuiltCallService.init(
                    application,
                    AppConstants.appId,
                    AppConstants.appSign,
                    userName,
                    userName,
                    config
                )
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("username", userName)
                startActivity(intent)
            }
        }
    }
}