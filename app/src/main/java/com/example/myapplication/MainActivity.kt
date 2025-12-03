package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.home.HomeScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.select.SelectCategoryScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeScreen(
                            onScanClick = { navController.navigate("select") },
                            onSettingsClick = { /* TODO: settings later */ }
                        )
                    }
                    composable("select") {
                        SelectCategoryScreen(
                            onCategorySelected = {
                                navController.navigate("progress")
                            },
                            onGoProClick = {
                                // TODO: monetization screen
                            }
                        )
                    }
                }
            }
        }
    }
}
