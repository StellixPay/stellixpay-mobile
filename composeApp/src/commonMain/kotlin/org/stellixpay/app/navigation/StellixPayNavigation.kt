package org.stellixpay.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.stellixpay.app.screens.authentication.ForgotPasswordScreen
import org.stellixpay.app.screens.authentication.LoginScreen
import org.stellixpay.app.screens.authentication.SignUpScreen
import org.stellixpay.app.screens.home.HomeScreen
import org.stellixpay.app.screens.welcome.WelcomeScreen

/**
 * Routes for the StellixPay application
 */
object StellixPayDestinations {
    const val WELCOME_ROUTE = "welcome"
    const val LOGIN_ROUTE = "login"
    const val SIGNUP_ROUTE = "signup"
    const val FORGOT_PASSWORD_ROUTE = "forgot_password"
    const val HOME_ROUTE = "home"
}

/**
 * Main navigation component for the StellixPay application
 * Simple implementation that doesn't rely on Navigation Compose
 * This is a temporary implementation until the dependencies are properly resolved
 */
@Composable
fun StellixPayNavigation(
    startDestination: String = StellixPayDestinations.WELCOME_ROUTE
) {
    var currentRoute by remember { mutableStateOf(startDestination) }
    var backStack by remember { mutableStateOf(listOf<String>()) }
    
    fun navigate(route: String) {
        backStack = backStack + currentRoute
        currentRoute = route
    }
    
    fun popBackStack() {
        if (backStack.isNotEmpty()) {
            currentRoute = backStack.last()
            backStack = backStack.dropLast(1)
        }
    }
    
    fun navigateWithPopUp(route: String, popUpTo: String, inclusive: Boolean = false) {
        val index = backStack.indexOf(popUpTo)
        if (index != -1) {
            backStack = if (inclusive) {
                backStack.subList(0, index)
            } else {
                backStack.subList(0, index + 1)
            }
        }
        currentRoute = route
    }
    
    when (currentRoute) {
        StellixPayDestinations.WELCOME_ROUTE -> {
            WelcomeScreen(
                onGetStartedClick = { navigate(StellixPayDestinations.SIGNUP_ROUTE) },
                onLoginClick = { navigate(StellixPayDestinations.LOGIN_ROUTE) }
            )
        }
        StellixPayDestinations.LOGIN_ROUTE -> {
            LoginScreen(
                onLoginSuccess = { 
                    navigateWithPopUp(
                        StellixPayDestinations.HOME_ROUTE,
                        StellixPayDestinations.WELCOME_ROUTE,
                        true
                    )
                },
                onForgotPasswordClick = { navigate(StellixPayDestinations.FORGOT_PASSWORD_ROUTE) },
                onBackClick = { popBackStack() }
            )
        }
        StellixPayDestinations.SIGNUP_ROUTE -> {
            SignUpScreen(
                onSignUpSuccess = { 
                    navigateWithPopUp(
                        StellixPayDestinations.HOME_ROUTE,
                        StellixPayDestinations.WELCOME_ROUTE,
                        true
                    )
                },
                onBackClick = { popBackStack() }
            )
        }
        StellixPayDestinations.FORGOT_PASSWORD_ROUTE -> {
            ForgotPasswordScreen(
                onResetRequestSent = { popBackStack() },
                onBackClick = { popBackStack() }
            )
        }
        StellixPayDestinations.HOME_ROUTE -> {
            HomeScreen()
        }
    }
} 