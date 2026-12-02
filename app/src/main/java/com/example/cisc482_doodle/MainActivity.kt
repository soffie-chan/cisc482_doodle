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

//Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.runtime.mutableStateListOf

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

data class CanvasArt(
    val points: List<Offset>,
    val color: Color,
    val width: Float
)

@Composable
fun ToolBar(modifier: Modifier = Modifier) {
    var colorMenuExpanded by remember { mutableStateOf(false) } //Dropdown
    var brushColor by remember { mutableStateOf(Color.Black) } //Brush Color
    var brushSize by remember { mutableIntStateOf(5) } //Brush Size
    val currentPoints = remember { mutableStateListOf<Offset>() } //Current stroke
    val strokes = remember { mutableStateListOf<CanvasArt>() } //Stuff on the canvas
    var isErasing by remember { mutableStateOf(false) }

    Button(
        onClick = {
            isErasing = !isErasing
        }
    ) {
        Text(
            if (isErasing) "Switch to Draw"
            else "Switch to Eraser"
        )
    }

    Column(modifier = modifier) {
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
                strokes.clear()
                currentPoints.clear()
            }
        ) {
            Text("Clear Canvas")
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            currentPoints.clear()
                            currentPoints.add(offset)
                        },
                        onDrag = { change, dragAmount ->
                            val x = change.position.x.coerceIn(0f, size.width.toFloat())
                            val y = change.position.y.coerceIn(0f, size.height.toFloat())

                            currentPoints.add(Offset(x, y))
                        },
                        onDragEnd = {
                            strokes.add(
                                CanvasArt(
                                    points = currentPoints.toList(),
                                    color = if (isErasing) Color.White else brushColor,
                                    width = brushSize.toFloat()
                                )
                            )
                            currentPoints.clear()
                        }
                    )
                }
        ) {
            drawRect(Color.White)

// Draw completed strokes - this is the stuff on the Canvas
            for (stroke in strokes) {
                if (stroke.points.size > 1) {
                    val drawingPath = Path().apply {
                        moveTo(stroke.points[0].x, stroke.points[0].y)

                        for (point in stroke.points.drop(1)) {
                            lineTo(point.x, point.y)
                        }
                    }

                    drawPath(
                        path = drawingPath,
                        color = stroke.color,
                        style = Stroke(width = stroke.width.dp.toPx())
                    )
                }
            }

// Draw the stroke currently in progress - the stuff that appears as you draw
            if (currentPoints.size > 1) {
                val drawingPath = Path().apply {
                    moveTo(currentPoints[0].x, currentPoints[0].y)

                    for (point in currentPoints.drop(1)) {
                        lineTo(point.x, point.y)
                    }
                }

                drawPath(
                    path = drawingPath,
                    color = if (isErasing) Color.White else brushColor,
                    style = Stroke(width = brushSize.dp.toPx())
                )
            }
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