package com.ronn.krevion.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ronn.krevion.ui.theme.screens.Homescreens.Homescreen
import com.ronn.krevion.ui.theme.screens.calc.Calculatorscreen
import com.ronn.krevion.ui.theme.screens.dash.Dashboardscreen
import com.ronn.krevion.ui.theme.screens.intent.Intentscreen
import com.ronn.krevion.ui.theme.screens.loginscreen.Loginscreen
import com.ronn.krevion.ui.theme.screens.signupscreen.Registerscreen
import com.ronn.krevion.ui.theme.screens.splash.Splashscreen


@Composable
fun Appnavhost(modifier: Modifier = Modifier,
               navController: NavHostController= rememberNavController(),
               startDestination: String= ROUTE_SPLASH) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination,
    ) {
        composable(ROUTE_SPLASH){
            Splashscreen(navController)
        }
        composable(ROUTE_HOME){
            Homescreen(navController)
        }
        composable(ROUTE_SIGNUP){
            Registerscreen(navController)
        }
        composable(ROUTE_LOGIN){
            Loginscreen(navController)
        }
        composable(ROUTE_DASHBOARD){
            Dashboardscreen(navController)
        }
        composable(ROUTE_INTENT){
            Intentscreen(navController)
        }
        composable(ROUTE_CALC){
            Calculatorscreen(navController)
        }
    }
}
