package vcnmb.rwanvig.jetpackbackpoki.poki

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import vcnmb.rwanvig.jetpackbackpoki.navigation.AppRoutes

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonApp(viewModel: PokemonViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavItems = listOf(
        BottomNavItem("Home", Icons.Default.Home, AppRoutes.HOME),
        BottomNavItem("About", Icons.Default.Info, AppRoutes.ABOUT)
    )

    Scaffold(
        bottomBar = {
            // Only show bottom bar on top-level screens
            if (currentRoute == AppRoutes.HOME || currentRoute == AppRoutes.ABOUT) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    // Pop up to the start destination to avoid building a
                                    // large stack
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                            },
                            icon = {
                                Icon(
                                    item.icon, contentDescription =
                                        item.label
                                )
                            },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
    @Composable
    fun AppNavHost(
        navController: NavHostController,
        viewModel: PokemonViewModel,
        modifier: Modifier = Modifier
    ) {
        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = modifier
        ) {
            composable(AppRoutes.HOME) {
                HomeScreen(viewModel = viewModel, onPokemonClick = { pokemonName ->
                    navController.navigate(AppRoutes.createDetailRoute(pokemonName))
                })
            }
            composable(AppRoutes.ABOUT) {
                AboutScreen()
            }
            composable(AppRoutes.DETAIL) { backStackEntry ->
                val pokemonName = backStackEntry.arguments?.getString("pokemonName")
                DetailScreen(
                    viewModel = viewModel,
                    pokemonName = pokemonName ?: "",
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }