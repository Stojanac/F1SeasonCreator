
package com.example.f1seasoncreator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = F1Red,
    onPrimary = DarkText,

    secondary = DarkSurfaceVariant,
    onSecondary = DarkText,

    tertiary = DarkTextSecondary,
    onTertiary = DarkBackground,

    background = DarkBackground,
    onBackground = DarkText,

    surface = DarkSurface,
    onSurface = DarkText,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,

    error = ErrorRed,
    onError = DarkText
)

private val LightColorScheme = lightColorScheme(
    primary = F1Red,
    onPrimary = Color.White,

    secondary = LightSurfaceVariant,
    onSecondary = LightText,

    tertiary = LightTextSecondary,
    onTertiary = LightBackground,

    background = LightBackground,
    onBackground = LightText,

    surface = LightSurface,
    onSurface = LightText,

    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,

    error = ErrorRed,
    onError = Color.White
)

@Composable
fun F1SeasonCreatorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
