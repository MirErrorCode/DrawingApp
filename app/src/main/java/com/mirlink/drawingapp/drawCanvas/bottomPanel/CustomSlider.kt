package com.mirlink.drawingapp.drawCanvas.bottomPanel

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.PathSegment


@Composable
fun CustomSlider(onChange: (Float) -> Unit) {

    var position by remember {
        mutableStateOf(0.05f)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Line width: ${(position * 100).toInt()}")
        Slider(value = position, onValueChange = {
            val tempPos = if (it > 0) it
            else {
                0.01f
            }
            position = tempPos
            onChange(tempPos * 100)
        })
    }


}