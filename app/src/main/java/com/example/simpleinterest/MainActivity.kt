package com.example.simpleinterest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleInterestApp()
        }
    }
}

@Composable
fun SimpleInterestApp() {
    var principal by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var interest by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Principal input
        OutlinedTextField(
            value = principal,
            onValueChange = { principal = it },
            label = { Text("Principal") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Rate input
        OutlinedTextField(
            value = rate,
            onValueChange = { rate = it },
            label = { Text("Rate (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Time input
        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Time (years)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Calculate button
        Button(
            onClick = {
                val p = principal.toDoubleOrNull()
                val r = rate.toDoubleOrNull()
                val t = time.toDoubleOrNull()
                interest = if (p != null && r != null && t != null) {
                    val si = (p * r * t) / 100
                    if (si % 1.0 == 0.0) si.toInt().toString() else si.toString()
                } else {
                    "Invalid input"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Simple Interest")
        }

        // Show result
        Text(
            text = "Simple Interest: $interest",
            fontSize = 24.sp,
            color = androidx.compose.ui.graphics.Color(0xFF006400) //color
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SimpleInterestPreview() {
    SimpleInterestApp()
}
