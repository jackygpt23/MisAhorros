package com.example.misahorros

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.misahorros.data.AppDatabase
import com.example.misahorros.data.Usuario
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val nombre = findViewById<EditText>(R.id.etNombre)
        val email = findViewById<EditText>(R.id.etEmail)
        val password = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "mis_ahorros_db").build()

        btnRegister.setOnClickListener {
            lifecycleScope.launch {
                val nuevoUsuario = Usuario(nombre = nombre.text.toString(), email = email.text.toString(), password = password.text.toString())
                db.usuarioDao().registrarUsuario(nuevoUsuario)
                runOnUiThread {
                    Toast.makeText(applicationContext, "Usuario registrado con éxito", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
