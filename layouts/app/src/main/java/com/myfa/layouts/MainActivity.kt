package com.myfa.layouts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myfa.layouts.ui.theme.LayoutsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LayoutsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RowExample() {

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "Apple", fontSize = 30.sp)
        Text(text = "Banana", fontSize = 30.sp)
        Text(text = "Grapes", fontSize = 30.sp)
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ColumnExample() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Book 01", fontSize = 30.sp)
        Text(text = "Book 02", fontSize = 30.sp)
        Text(text = "Book 03", fontSize = 30.sp)
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ColumnExample02() {

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Login Here", fontSize = 30.sp)

        OutlinedTextField(
            value = "",
            onValueChange = { },
            label = { Text(text = "Enter Your Name") }
        )

        OutlinedTextField(
            value = "",
            onValueChange = { },
            label = { Text(text = "Your Email") }
        )
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BoxExample() {

    Box(
        modifier = Modifier.fillMaxSize().padding(all = 100.dp)
    ) {
        Text(
            text = "Note 01",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        Text(
            text = "Note 02",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        Text(
            text = "Note 03",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }

}