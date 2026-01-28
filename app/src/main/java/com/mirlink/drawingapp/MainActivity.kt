package com.mirlink.drawingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.mirlink.drawingapp.drawCanvas.bottomPanel.BottomPanel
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
            val pathList = remember {
                mutableStateListOf(PathData())
            }
            DrawingAppTheme {
                Column() {
                    DrawCanvas(pathData, pathList)
                    BottomPanel(
                        { color ->
                            pathData.value = pathData.value.copy(
                                color = color
                            )
                        },
                        { lineWidth ->
                            pathData.value = pathData.value.copy(
                                lineWidth = lineWidth
                            )
                        },
                        {
                            if (pathList.isNotEmpty()) {
                                pathList.removeLast()
                            }
                        }
                    ){
                        cap ->
                        pathData.value = pathData.value.copy(
                            cap = cap
                        )

                    }
                }

            }
        }
    }
}





