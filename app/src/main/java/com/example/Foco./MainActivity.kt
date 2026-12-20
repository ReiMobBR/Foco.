package com.example.flexaolock

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(64, 96, 64, 64)
        }

        val title = TextView(this).apply {
            text = "FlexãoLock (5 Flexões)"
            textSize = 24f
        }

        val btnCamera = Button(this).apply {
            text = "1. Permitir Câmera Frontal"
            setOnClickListener {
                if (ContextCompat.checkSelfPermission(this@MainActivity, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED
                ) {
                    ActivityCompat.requestPermissions(
                        this@MainActivity,
                        arrayOf(Manifest.permission.CAMERA),
                        100
                    )
                }
            }
        }

        val btnAccessibility = Button(this).apply {
            text = "2. Ativar Acessibilidade (Bloqueio)"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val btnTest = Button(this).apply {
            text = "3. Testar Tela de 5 Flexões"
            setOnClickListener {
                startActivity(Intent(this@MainActivity, LockActivity::class.java))
            }
        }

        layout.addView(title)
        layout.addView(btnCamera)
        layout.addView(btnAccessibility)
        layout.addView(btnTest)
        setContentView(layout)
    }
}

  
