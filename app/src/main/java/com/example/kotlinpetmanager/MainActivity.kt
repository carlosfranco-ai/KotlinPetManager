
package com.example.kotlinpetmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlinpetmanager.ui.theme.KotlinPetManagerTheme
import com.example.kotlinpetmanager.ui.view.PacienteScreen
import com.example.kotlinpetmanager.viewmodel.PacienteViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            KotlinPetManagerTheme {

                val pacienteViewModel: PacienteViewModel = viewModel()

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    PacienteScreen(
                        viewModel = pacienteViewModel
                    )
                }
            }
        }
    }
}
