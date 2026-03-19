package com.example.flightscry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlightUI()
        }
    }
}

@Composable
fun FlightUI() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.padding(16.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Flight: SK123", style = MaterialTheme.typography.headlineSmall)

                Spacer(modifier = Modifier.height(10.dp))

                Text("Departure: DEL - 10:00 AM")

                Spacer(modifier = Modifier.height(5.dp))

                Text("Arrival: MUM - 12:00 PM")
            }
        }
    }
}