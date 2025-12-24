package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.ui.AddEditStudentScreen
import com.example.myapplication.ui.StudentListScreen
import com.example.myapplication.ui.StudentViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                StudentApp()
            }
        }
    }
}

@Composable
fun StudentApp() {
    val navController = rememberNavController()
    val viewModel: StudentViewModel = viewModel(factory = StudentViewModel.Factory)

    NavHost(navController = navController, startDestination = "student_list") {
        composable("student_list") {
            StudentListScreen(navController = navController, viewModel = viewModel)
        }
        composable("add_student") {
            AddEditStudentScreen(navController = navController, viewModel = viewModel)
        }
        composable(
            "edit_student/{studentId}",
            arguments = listOf(navArgument("studentId") { type = NavType.IntType })
        ) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getInt("studentId")
            AddEditStudentScreen(navController = navController, viewModel = viewModel, studentId = studentId)
        }
    }
}
