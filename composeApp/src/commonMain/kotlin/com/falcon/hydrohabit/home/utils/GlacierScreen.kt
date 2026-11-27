package com.falcon.hydrohabit.home.utils

import com.falcon.hydrohabit.tracking.formatMl
import com.falcon.hydrohabit.tracking.groupThousands
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.falcon.hydrohabit.ui.theme.fontFamilyLight
import com.falcon.hydrohabit.ui.theme.primaryBlack
import com.falcon.hydrohabit.ui.theme.waterColor
import hydrohabit.composeapp.generated.resources.Res
import hydrohabit.composeapp.generated.resources.water_svg
import org.jetbrains.compose.resources.painterResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.falcon.hydrohabit.ui.GoalSourcesDialog
import com.falcon.hydrohabit.ui.GoalSourcesLink

@Composable
fun GlacierScreen(
    modifier: Modifier = Modifier,
    onWaterTrackingResourceAmount: Int,
    onTotalWaterTrackingResourceAmount: Int,
    screenWidth: Dp,
    screenHeight: Dp
) {
    var showSources by remember { mutableStateOf(false) }
    val waterPercentageFilled = animateFloatAsState(
        targetValue = onWaterTrackingResourceAmount.toFloat() / onTotalWaterTrackingResourceAmount.toFloat().coerceAtLeast(1f),
        label = "water",
        animationSpec = tween(durationMillis = 1000)
    )
    Column(
        modifier = modifier.size(screenWidth, screenHeight),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(Res.drawable.water_svg),
                contentDescription = null,
                modifier = Modifier.size(22.dp, 14.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${groupThousands(onWaterTrackingResourceAmount)} of ${formatMl(onTotalWaterTrackingResourceAmount)}",
                modifier = Modifier,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontFamily = fontFamilyLight,
                    fontWeight = FontWeight(400),
                    color = primaryBlack,
                    textAlign = TextAlign.Center,
                )
            )
        }
        GoalSourcesLink(onClick = { showSources = true }, label = "How is my goal calculated?")
        if (showSources) GoalSourcesDialog(onDismiss = { showSources = false })
        Spacer(modifier = Modifier.height(4.dp))
        Glacier(
            screenHeight = screenHeight,
            screenWidth = screenWidth,
            waterPercentageFilled = waterPercentageFilled,
            modifier = Modifier.aspectRatio(0.8f)
        )
    }
}

@Composable
fun Glacier(
    screenWidth: Dp,
    screenHeight: Dp,
    waterPercentageFilled: State<Float>,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.offset(x = 30.dp)) {
        val width = size.width - 150f
        val height = size.height
        val waterWavesYPosition = (1 - waterPercentageFilled.value) * width
        val waterPath = Path().apply {
            moveTo(x = width / 2, y = 0f)
            lineTo(x = width * 0.56f, y = height * 0.08f)
            lineTo(x = width * 0.69f, y = height * 0.13f)
            lineTo(x = width * 0.77f, y = height * 0.21f)
            lineTo(x = width * 0.84f, y = height * 0.20f)
            lineTo(x = width * 0.90f, y = height * 0.24f)
            lineTo(x = width * 0.93f, y = height * 0.34f)
            lineTo(x = width * 0.82f, y = height * 0.64f)
            lineTo(x = width * 0.76f, y = height * 0.69f)
            lineTo(x = width * 0.74f, y = height * 0.85f)
            lineTo(x = width * 0.55f, y = height)
            lineTo(x = width * 0.20f, y = height * 0.70f)
            lineTo(x = width * 0.08f, y = height * 0.30f)
            lineTo(x = width * 0.21f, y = height * 0.17f)
            lineTo(x = width * 0.32f, y = height * 0.12f)
            lineTo(x = width * 0.33f, y = height * 0.08f)
            close()
        }
        drawPath(waterPath, Color.Black, style = Stroke(width = 0.8f))
        clipPath(waterPath) {
            drawRect(color = Color(0XFFEFEFEF), size = size)
            val waterFillPath = Path().apply {
                moveTo(x = 0f, y = waterWavesYPosition)
                lineTo(x = size.width, y = waterWavesYPosition)
                lineTo(x = size.width, y = size.height)
                lineTo(x = 0f, y = size.height)
                close()
            }
            drawPath(waterFillPath, waterColor)
        }
    }
}
