package com.example.f1seasoncreator

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.f1seasoncreator.screens.CreateSeasonScreen
import com.example.f1seasoncreator.screens.HomeScreen
import com.example.f1seasoncreator.screens.MySeasonsScreen
import com.example.f1seasoncreator.screens.TeamsScreen

@Composable
fun AppNavigation(darkTheme: Boolean, onThemeChange: (Boolean) -> Unit) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable("home"){
            HomeScreen(
                onCreateSeason = {
                    navController.navigate("createSeason")
                },
                onTeams = {
                    navController.navigate("teams")
                },
                onMySeasons = {
                    navController.navigate("mySeasons")
                },
                darkTheme = darkTheme,
                onThemeChange = onThemeChange
            )
        }

        composable("createSeason"){
            CreateSeasonScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("teams"){
            TeamsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("mySeasons"){
            MySeasonsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}