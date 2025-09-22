package com.example.myrecipeapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

@Composable
fun RecipeApp(navController: NavHostController){
    val recipeViewModel:MainViewModel = viewModel()
    val viewstate by recipeViewModel.CategoriesState

    NavHost(navController=navController, startDestination=Screen.RecipeScreen.route){
        composable(route = Screen.RecipeScreen.route){
            RecipeScreen(viewstate = viewstate, navigateToDetails = {
                // This part is responsible for passing the data from current screen to detail screen.
                navController.currentBackStackEntry?.savedStateHandle?.set("cat",it)
                // this part is responsible for implementing navigateToDetails functions and naviagte to CetgoryDetailsScreen
                navController.navigate(Screen.DetailScreen.route)
            })
        }
        composable(route = Screen.DetailScreen.route){
            //fetching the data in a variable Category of type Category passed in currentbackstack from RecipeScreen to previousbackstack of CategoryDetailScreen
            val category = navController.previousBackStackEntry?.savedStateHandle?.get<Category>("cat") ?: Category("","","","")
            CategoryDetailsScreen(category = category)
        }
    }
}