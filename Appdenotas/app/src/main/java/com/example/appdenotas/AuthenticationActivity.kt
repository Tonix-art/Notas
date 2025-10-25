package com.example.appdenotas


import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import com.google.android.material.textfield.TextInputEditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AuthenticationActivity : AppCompatActivity() {

    private val PREFS_NAME = "notitas_prefs"
    private val KEY_LOGGED_IN = "logged_in"
    private val KEY_EMAIL = "user_email"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Si ya estaba logueado, ir directo a MainActivity
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (prefs.getBoolean(KEY_LOGGED_IN, false)) {
            startMainAndFinish()
            return
        }

        setContentView(R.layout.activity_authentication2)

        val emailEditText = findViewById<TextInputEditText>(R.id.emailEditText)
        val continueButton = findViewById<Button>(R.id.continueButton)
        val termsCheckbox = findViewById<CheckBox>(R.id.termsCheckbox)

        continueButton.setOnClickListener {
            val email = emailEditText.text?.toString()?.trim() ?: ""
            val acceptedTerms = termsCheckbox.isChecked

            if (!acceptedTerms) {
                Toast.makeText(this, "Acepta los términos para continuar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Ingresa un correo válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Guardar estado de sesión
            prefs.edit()
                .putBoolean(KEY_LOGGED_IN, true)
                .putString(KEY_EMAIL, email)
                .apply()

            startMainAndFinish()
        }
    }

    private fun startMainAndFinish() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}