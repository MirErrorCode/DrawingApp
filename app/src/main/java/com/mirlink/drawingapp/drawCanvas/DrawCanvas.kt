package com.mirlink.drawingapp.drawCanvas

import android.R.attr.pathData
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput


@Composable
fun DrawCanvas(
    pathData: MutableState<PathData>,
    pathList: SnapshotStateList<PathData>
) {
    var tempPath by remember { mutableStateOf(Path()) }
    var lastPoint by remember { mutableStateOf<Offset?>(null) }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.70f)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { offset ->
                        lastPoint = offset
                        tempPath = Path().apply {
                            moveTo(offset.x, offset.y)
                        }
                    },
                    onDrag = { change, _ ->
                        val prev = lastPoint ?: return@detectDragGestures
                        val current = change.position

                        tempPath = Path().apply {
                            addPath(tempPath)
                            moveTo(prev.x, prev.y)
                            lineTo(current.x, current.y)
                        }

                        lastPoint = current
                    },
                    onDragEnd = {
                        pathList.add(pathData.value.copy(path = tempPath))
                        tempPath = Path()
                        lastPoint = null
                    }
                )
            }
    ) {
        pathList.forEach { data ->
            drawPath(
                data.path,
                color = data.color,
                style = Stroke(data.lineWidth, cap = data.cap)
            )
        }

        drawPath(
            tempPath,
            color = pathData.value.color,
            style = Stroke(pathData.value.lineWidth, cap = pathData.value.cap)
        )
    }
}
