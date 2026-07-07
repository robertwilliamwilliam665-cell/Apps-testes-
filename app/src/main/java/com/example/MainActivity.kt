package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.ConversionViewModel
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.ConverterScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.MyApplicationTheme

enum class ScreenState {
    Splash,
    Main,
    About
}

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: ConversionViewModel = viewModel()
      val isDarkTheme by viewModel.isDarkTheme.collectAsState()

      MyApplicationTheme(darkTheme = isDarkTheme) {
        var currentScreen by remember { mutableStateOf(ScreenState.Splash) }

        when (currentScreen) {
          ScreenState.Splash -> {
            SplashScreen(onNavigateToMain = { currentScreen = ScreenState.Main })
          }
          ScreenState.Main -> {
            ConverterScreen(
              viewModel = viewModel,
              onNavigateToAbout = { currentScreen = ScreenState.About }
            )
          }
          ScreenState.About -> {
            AboutScreen(
              viewModel = viewModel,
              onBack = { currentScreen = ScreenState.Main }
            )
          }
        }
      }
    }
  }
}

