package com.example.f1seasoncreator.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onCreateSeason: () -> Unit,
    onTeams: () -> Unit,
    onMySeasons: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF121212)).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "F1 SEASON CREATOR",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
            )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "CREATE YOUR OWN FORMULA 1 SEASON",
            fontSize = 12.sp,
            color = Color(0xFFAAAAAA)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onCreateSeason,

            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE10600),
                contentColor = Color.White
            )
        ) {
            Text("Kreiraj F1 sezonu")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onTeams,

            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE10600),
                contentColor = Color.White
            )
        ) {
            Text("Timovi")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onMySeasons,

            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE10600),
                contentColor = Color.White
            )
        ) {
            Text("Pregledaj moje F1 sezone")
        }
    }
}