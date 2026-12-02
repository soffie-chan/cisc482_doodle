package com.example.cisc482_doodle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cisc482_doodle.ui.theme.CISC482_DoodleTheme

//Imports I Added
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableIntStateOf

//Toolbar
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.ui.graphics.Color

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CISC482_DoodleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ToolBar(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ToolBar(modifier: Modifier = Modifier) {
    var message by remember { mutableStateOf("Soffie's Doodles!\n") }
    var colorMenuExpanded by remember { mutableStateOf(false) }
    var brushColor by remember { mutableStateOf(Color.Black) }
    var brushSize by remember { mutableIntStateOf(5) }

    Column(modifier = modifier) {
        Text(text = message)
        Text(text = "Brush Size: $brushSize")

        Row {
            Button(
                onClick = {
                    brushSize += 1
                }
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    brushSize -= 1
                }
            ) {
                Text("-")
            }
        }

        Text(text = "Brush Color: $brushColor")
        Box {
            Button(
                onClick = {
                    colorMenuExpanded = true
                }

            ) {
                Text("Choose Color")
            }

            DropdownMenu(
                expanded = colorMenuExpanded,
                onDismissRequest = {
                    colorMenuExpanded = false
                }
            ) {
                DropdownMenuItem(
                    text = { Text("Black") },
                    onClick = {
                        brushColor = Color.Black
                        colorMenuExpanded = false
                    }
                )

                DropdownMenuItem(
                    text = { Text("Red") },
                    onClick = {
                        brushColor = Color.Red
                        colorMenuExpanded = false
                    }
                )

                DropdownMenuItem(
                    text = { Text("Blue") },
                    onClick = {
                        brushColor = Color.Blue
                        colorMenuExpanded = false
                    }
                )

                DropdownMenuItem(
                    text = { Text("Green") },
                    onClick = {
                        brushColor = Color.Green
                        colorMenuExpanded = false
                    }
                )
            }
        }

        Button(
            onClick = {
                message = "Ready to draw!"
            }
        ) {
            Text("Clear Canvas")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ToolBarPreview() {
    CISC482_DoodleTheme {
        ToolBar()
    }
}