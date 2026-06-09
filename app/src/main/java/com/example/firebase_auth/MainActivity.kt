package com.example.firebase_auth

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var btnSignup: Button
    private lateinit var btnLogin: Button
    private lateinit var btnForgotPassword: Button
    private lateinit var btnChangePassword: Button
    private lateinit var btnRemoveUser: Button
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Initialize UI Elements
        btnSignup = findViewById(R.id.btn_signup)
        btnLogin = findViewById(R.id.btn_login)
        btnForgotPassword = findViewById(R.id.btn_forgot_password)
        btnChangePassword = findViewById(R.id.btn_change_password)
        btnRemoveUser = findViewById(R.id.btn_remove_user)

        // Apply smooth cascading entry animations onto all 5 buttons
        setupButtonAnimations()

        // 1. Navigate to SignupActivity
        btnSignup.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }

        // 2. Navigate to LoginActivity
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        // 3. Navigate to ForgotPasswordActivity
        btnForgotPassword.setOnClickListener {
            val intent = Intent(this, ForgotPasswordActivity::class.java)
            startActivity(intent)
        }

        // 4. Navigate to ChangePasswordActivity
        btnChangePassword.setOnClickListener {
            if (auth.currentUser != null) {
                val intent = Intent(this, ChangePasswordActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please Log In first to access this screen!", Toast.LENGTH_LONG).show()
            }
        }

        // 5. Remove User Operation
        btnRemoveUser.setOnClickListener {
            val user = auth.currentUser

            if (user != null) {
                // Show a confirmation dialog box first for safety
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Delete Account")
                builder.setMessage("Are you absolutely sure you want to permanently delete your account?")

                builder.setPositiveButton("Yes, Delete") { _, _ ->
                    user.delete()
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(this, "Account successfully removed!", Toast.LENGTH_LONG).show()
                            } else {
                                Toast.makeText(this, "Deletion Failed: ${task.exception?.message}. Try logging out and back in first.", Toast.LENGTH_LONG).show()
                            }
                        }
                }
                builder.setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
                builder.show()

            } else {
                Toast.makeText(this, "No user is currently logged in!", Toast.LENGTH_LONG).show()
            }
        }
    }

    /**
     * Animates buttons cascading down step-by-step
     */
    private fun setupButtonAnimations() {
        val animSignup = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)
        val animLogin = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)
        val animForgot = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)
        val animChange = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)
        val animRemove = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)

        // Delay step increments (in milliseconds)
        animLogin.startOffset = 150
        animForgot.startOffset = 300
        animChange.startOffset = 450
        animRemove.startOffset = 600

        // Execute animation triggers
        btnSignup.startAnimation(animSignup)
        btnLogin.startAnimation(animLogin)
        btnForgotPassword.startAnimation(animForgot)
        btnChangePassword.startAnimation(animChange)
        btnRemoveUser.startAnimation(animRemove)
    }
}