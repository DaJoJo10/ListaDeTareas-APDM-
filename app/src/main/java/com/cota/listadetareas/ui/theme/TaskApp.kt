package com.cota.listadetareas.ui.theme

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cota.listadetareas.data.TaskViewModel
import com.cota.listadetareas.ui.theme.screens.AddTaskScreen
import com.cota.listadetareas.ui.theme.screens.TaskListScreen

@Composable
fun TaskApp(viewModel: TaskViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            TaskListScreen(
                viewModel = viewModel,
                onAddTask = { navController.navigate("add") }
            )
        }
        composable("add") {
            AddTaskScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}