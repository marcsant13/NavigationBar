package com.marcos.navigationcompose.ui.modelnavigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavIItem (val route: String, val label: String, val icon: ImageVector){
    object Home: BottomNavIItem("home", "Home", Icons.Default.Home)
    object Profile: BottomNavIItem("profile", "Profile", Icons.Default.Person)
    object Settings: BottomNavIItem("settings", "Settings", Icons.Default.Settings)
}