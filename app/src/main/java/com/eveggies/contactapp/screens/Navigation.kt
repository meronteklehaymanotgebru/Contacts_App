package com.eveggies.contactapp.screens

import AddContactScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.eveggies.contactapp.viewmodel.ContactsViewModel

sealed class Screens(val route: String) {
    object Contacts : Screens("contacts")
    object AddContact : Screens("addContact")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screens.Contacts.route
    ) {
        composable(Screens.Contacts.route) {
            ContactsScreen(onClickAddContact = {
                navController.navigate(Screens.AddContact.route)
            })
        }
        composable(Screens.AddContact.route) {
            AddContactScreen(onClickBack = {navController.popBackStack()})
        }
    }
}