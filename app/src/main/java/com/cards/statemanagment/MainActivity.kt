package com.cards.statemanagment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cards.statemanagment.ui.theme.StatemanagmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StatemanagmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StateHoistingParent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//@Preview(showSystemUi = true, showBackground = true)
@Composable
fun StateManagementExample(modifier: Modifier) {

    // remember keeps this value during recomposition

    // mutableStateOf holds a value that can change
    // & triggers recomposition when the value changes
    var score by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Score: $score",
            fontSize = 30.sp
        )

        Row() {

            Button(
                onClick = { score++ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Increase")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { score-- },
                modifier = Modifier.weight(1f),
                enabled = score > 0
            ) {
                Text("Decrease")
            }
        }

    }
}

@Composable
fun RememberSaveableExample(modifier: Modifier) {

    // rememberSaveable saves the state during configuration changes
    var score by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Score: $score",
            fontSize = 30.sp
        )

        Row() {

            Button(
                onClick = { score++ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Increase")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { score-- },
                modifier = Modifier.weight(1f),
                enabled = score > 0
            ) {
                Text("Decrease")
            }
        }

    }

}

@Composable
fun StateHoistingParent(modifier: Modifier) {

    var score by remember { mutableStateOf(0) }

    CounterChild(
        score = score,
        increment = { score++ },
        decrement = { score-- }
    )
}

@Composable
fun CounterChild(
    score: Int,
    increment: () -> Unit,
    decrement: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Score: $score",
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row() {

            Button(
                onClick = { increment() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Increase")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = { decrement() },
                modifier = Modifier.weight(1f),
                enabled = score > 0
            ) {
                Text("Decrease")
            }
        }

    }

}