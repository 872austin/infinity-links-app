package com.infinitylinks.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.infinitylinks.ContactScreen
import com.example.infinitylinks.HomeScreen
import com.infinitylinks.app.auth.AuthViewModel
import com.infinitylinks.app.screens.ContactScreen
import com.infinitylinks.app.screens.HomeScreen
import com.infinitylinks.app.screens.ShopScreen

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Filled.Home)
    object Shop : Screen("shop", "Shop", Icons.Filled.ShoppingCart)
    object Contact : Screen("contact", "Contact", Icons.Filled.Email)
}

val screens = listOf(Screen.Home, Screen.Shop, Screen.Contact)

@Composable
fun <AuthViewModel> NavGraph(authViewModel: AuthViewModel) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route
                screens.forEach { screen ->
                    NavigationBarItem(
                        selected = currentDestination == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(navController)
            }
            composable(Screen.Shop.route) {
                ShopScreen(navController)
            }
            composable(Screen.Contact.route) {
                ContactScreen(navController)
            }
        }
    }
}

@Composable
fun ShopScreen(navController: NavHostController) {
    TODO("Not yet implemented")
}
