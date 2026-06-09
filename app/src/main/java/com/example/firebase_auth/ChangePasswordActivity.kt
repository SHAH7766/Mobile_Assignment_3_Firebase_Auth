package com.example.firebase_auth

import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class ChangePasswordActivity : AppCompatActivity() {

    private lateinit var txtNewPass: EditText
    private lateinit var btnUpdate: Button
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        auth = FirebaseAuth.getInstance()

        txtNewPass = findViewById(R.id.txt_new_password)
        btnUpdate = findViewById(R.id.btn_update_password)

        btnUpdate.setOnClickListener {
            val user = auth.currentUser

            if (user == null) {
                Toast.makeText(this, "Please Log In first!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val newPassword = txtNewPass.text.toString().trim()

            if (TextUtils.isEmpty(newPassword)) {
                Toast.makeText(this, "Password field is empty!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPassword.length < 6) {
                Toast.makeText(this, "Password must be at least 6 characters!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            user.updatePassword(newPassword)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Password changed successfully!", Toast.LENGTH_SHORT).show()
                        finish() // Close the screen and return to main dashboard
                    } else {
                        Toast.makeText(this, "Failed: ${task.exception?.message}. Try logging in again.", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }
}