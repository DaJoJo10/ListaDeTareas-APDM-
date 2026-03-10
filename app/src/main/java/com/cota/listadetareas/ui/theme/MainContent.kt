package com.cota.listadetareas.ui

import com.cota.listadetareas.ui.screens.TaskListScreen
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.cota.listadetareas.ui.theme.TaskApp

@Composable
fun MainContent(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        TaskListScreen()
    }
}