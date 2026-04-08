package com.cota.listadetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.cota.listadetareas.ui.theme.ListaDeTareasTheme
import com.cota.listadetareas.ui.screens.TaskListScreen
import com.cota.listadetareas.ui.theme.TaskApp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskApp()
        }
    }
    @Preview(showBackground = true)
    @Composable
    fun VistaPrevia() {
        ListaDeTareasTheme {
            TaskApp()
        }
    }
}

