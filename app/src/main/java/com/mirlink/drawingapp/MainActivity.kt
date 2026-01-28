package com.mirlink.drawingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.mirlink.drawingapp.drawCanvas.BottomPanel
import com.mirlink.drawingapp.drawCanvas.DrawCanvas
import com.mirlink.drawingapp.drawCanvas.PathData
import com.mirlink.drawingapp.ui.theme.DrawingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val pathData = remember {
                mutableStateOf(PathData())
            }
            DrawingAppTheme {
                Column() {
                    DrawCanvas(pathData)
                    BottomPanel{
                        color ->
                        pathData.value = pathData.value.copy(
                            color = color
                        )
                    }
                }

                }
            }
        }
    }





