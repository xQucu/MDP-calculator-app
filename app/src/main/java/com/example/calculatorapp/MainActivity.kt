package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.calculatorapp.ui.screens.CalculatorScreen
import com.example.calculatorapp.ui.screens.MainMenuScreen
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

sealed class Screen {
    data object MainMenu : Screen()
    data class Calculator(val isAdvanced: Boolean) : Screen()

    companion object {
        val Saver: Saver<Screen, Any> = Saver(
            save = { screen ->
                when (screen) {
                    is MainMenu -> "main_menu"
                    is Calculator -> if (screen.isAdvanced) "advanced" else "simple"
                }
            },
            restore = { value ->
                when (value) {
                    "advanced" -> Calculator(isAdvanced = true)
                    "simple" -> Calculator(isAdvanced = false)
                    else -> MainMenu
                }
            }
        )
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorAppTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by rememberSaveable(stateSaver = Screen.Saver) {
        mutableStateOf<Screen>(Screen.MainMenu)
    }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            is Screen.MainMenu -> {
                MainMenuScreen(
                    onOpenSimple = { currentScreen = Screen.Calculator(isAdvanced = false) },
                    onOpenAdvanced = { currentScreen = Screen.Calculator(isAdvanced = true) }
                )
            }
            is Screen.Calculator -> {
                BackHandler {
                    currentScreen = Screen.MainMenu
                }
                CalculatorScreen(
                    isAdvanced = screen.isAdvanced,
                    onBack = { currentScreen = Screen.MainMenu }
                )
            }
        }
    }
}
