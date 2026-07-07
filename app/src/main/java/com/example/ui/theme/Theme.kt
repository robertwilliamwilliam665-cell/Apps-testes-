package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
    primary = PrimaryNeon,
    secondary = SecondaryNeon,
    tertiary = AccentNeon,
    background = PitchBlack,
    surface = DarkSteel,
    onPrimary = PitchBlack,
    onSecondary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    surfaceVariant = LightSteel,
    onSurfaceVariant = TextSecondary
  )

private val LightColorScheme =
  lightColorScheme(
    primary = PrimaryNeon,
    secondary = SecondaryNeon,
    tertiary = AccentNeon,
    background = Color(0xFFF5F6F8),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF111112),
    onSurface = Color(0xFF111112),
    surfaceVariant = Color(0xFFECEFF3),
    onSurfaceVariant = Color(0xFF5C6069)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Light theme by default as requested
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
