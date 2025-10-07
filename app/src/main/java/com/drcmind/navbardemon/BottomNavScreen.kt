package com.drcmind.navbardemon

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavScreen(val route: String, val title: String, val icon: ImageVector) {
    object Home : BottomNavScreen("home", "Accueil", Icons.Default.Home)
    object Profile : BottomNavScreen("profile", "Profil", Icons.Default.Person)
    object Settings : BottomNavScreen("settings", "Paramètres", Icons.Default.Settings)
}