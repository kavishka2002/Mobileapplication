package com.example.fieldresearchchecklist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fieldresearchchecklist.navigation.Routes
import com.example.fieldresearchchecklist.ui.theme.CreateTaskScreen
import com.example.fieldresearchchecklist.ui.theme.TaskListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Single source of truth for tasks - managed in MainActivity
            val tasks = remember { mutableStateListOf<String>() }
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = Routes.TASK_LIST
            ) {
                // Task List Screen
                composable(Routes.TASK_LIST) {
                    TaskListScreen(
                        tasks = tasks,
                        onAddTask = {
                            navController.navigate(Routes.CREATE_TASK)
                        }
                    )
                }

                // Create Task Screen
                composable(Routes.CREATE_TASK) {
                    CreateTaskScreen(
                        onSaveTask = { newTask ->
                            if (newTask.isNotBlank()) {
                                tasks.add(newTask)
                            }
                            navController.popBackStack()
                        },
                        onNavigateBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}