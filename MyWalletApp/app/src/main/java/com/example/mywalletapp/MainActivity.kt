package com.example.mywalletapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mywalletapp.ui.navigation.NavRoutes
import com.example.mywalletapp.ui.screens.AddEditTransactionScreen
import com.example.mywalletapp.ui.screens.CategoriesScreen
import com.example.mywalletapp.ui.screens.DashboardScreen
import com.example.mywalletapp.ui.screens.TransactionsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = NavRoutes.DASHBOARD) {
                        composable(NavRoutes.DASHBOARD) {
                            DashboardScreen(navController)
                        }
                        composable(NavRoutes.TRANSACTIONS) {
                            TransactionsScreen(navController)
                        }
                        composable(NavRoutes.ADD_EDIT_TRANSACTION) {
                            AddEditTransactionScreen(navController)
                        }
                        composable(NavRoutes.CATEGORIES) {
                            CategoriesScreen(navController)
                        }
                    }
                }
            }
        }
    }
}
