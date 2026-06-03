package com.example.miprimeraapphuntertech

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private var currentStep = 0

    private val projectParts = listOf(
        "AndroidManifest.xml declara la Activity principal.",
        "La carpeta java contiene la logica de la app.",
        "La carpeta res guarda textos, colores, layouts e imagenes.",
        "Gradle configura el proyecto y sus dependencias."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val partTitleText = findViewById<TextView>(R.id.partTitleText)
        val partDescriptionText = findViewById<TextView>(R.id.partDescriptionText)
        val nextButton = findViewById<Button>(R.id.nextButton)

        fun showStep() {
            partTitleText.text = getString(R.string.step_title, currentStep + 1)
            partDescriptionText.text = projectParts[currentStep]
        }

        showStep()

        nextButton.setOnClickListener {
            currentStep = (currentStep + 1) % projectParts.size
            showStep()
            Toast.makeText(this, R.string.toast_message, Toast.LENGTH_SHORT).show()
        }
    }
}
