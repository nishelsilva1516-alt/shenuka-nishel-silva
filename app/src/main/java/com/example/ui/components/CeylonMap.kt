package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TravelData
import com.example.model.TravelPlace
import kotlin.math.pow
import kotlin.math.sqrt

@Composable
fun CeylonMap(
    selectedPlace: TravelPlace?,
    onSelectedPlaceChange: (TravelPlace) -> Unit,
    modifier: Modifier = Modifier
) {
    val places = TravelData.places

    // Pulsing animation for active selected marker
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 8f,
        targetValue = 24f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_radius"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 0.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Interactive Travel Map",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tap any glowing anchor pin to discover secrets",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Sri Lanka",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            val terrainColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            val coastlineColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
            val mountainGradColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)
            val gridLineColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.03f)

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(places) {
                        detectTapGestures { offset ->
                            // Look for nearest place coordinates within 24dp tap radius
                            var closestPlace: TravelPlace? = null
                            var minDistance = 99999f
                            val width = size.width
                            val height = size.height

                            for (place in places) {
                                val px = place.mapX * width
                                val py = place.mapY * height
                                val dist = sqrt((offset.x - px).pow(2) + (offset.y - py).pow(2))
                                if (dist < minDistance && dist < 70f) { // ~24dp-30dp tap target tolerance
                                    minDistance = dist
                                    closestPlace = place
                                }
                            }
                            closestPlace?.let { onSelectedPlaceChange(it) }
                        }
                    }
            ) {
                val width = size.width
                val height = size.height

                // 1. Draw elegant explorer grid lines
                val numGrid = 8
                for (i in 1 until numGrid) {
                    val x = (width / numGrid) * i
                    drawLine(gridLineColor, Offset(x, 0f), Offset(x, height), strokeWidth = 1f)
                    val y = (height / numGrid) * i
                    drawLine(gridLineColor, Offset(0f, y), Offset(width, y), strokeWidth = 1f)
                }

                // 2. Draw Ceylon Peninsula Silhouette (Coast contour custom closed Path)
                val cX = width * 0.5f
                val cY = height * 0.5f

                val islandPath = Path().apply {
                    // Start at top northern tip (Jaffna/Point Pedro)
                    moveTo(width * 0.44f, height * 0.11f)
                    
                    // Curve down east side
                    quadraticTo(width * 0.54f, height * 0.22f, width * 0.65f, height * 0.35f) // Trincomalee region
                    quadraticTo(width * 0.75f, height * 0.52f, width * 0.73f, height * 0.72f) // Batticaloa/Yala region
                    
                    // Curve around south coast
                    quadraticTo(width * 0.65f, height * 0.84f, width * 0.52f, height * 0.86f) // Devinuwara
                    quadraticTo(width * 0.40f, height * 0.88f, width * 0.36f, height * 0.80f) // Galle
                    
                    // Curve up west coast
                    quadraticTo(width * 0.31f, height * 0.68f, width * 0.29f, height * 0.58f) // Colombo
                    quadraticTo(width * 0.32f, height * 0.44f, width * 0.35f, height * 0.34f) // Mannar / Kalpitiya
                    
                    // Curve up northwest coast back to Jaffna
                    quadraticTo(width * 0.34f, height * 0.18f, width * 0.44f, height * 0.11f)
                    close()
                }

                // Draw filled island landmass
                drawPath(
                    path = islandPath,
                    color = terrainColor
                )

                // Draw high-contrast coastline border
                drawPath(
                    path = islandPath,
                    color = coastlineColor,
                    style = Stroke(
                        width = 4f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 10f), 0f)
                    )
                )

                // 3. Draw Central Highland Mountains (radial gradient over the Ella/Kandy zone)
                val mountainCenter = Offset(width * 0.54f, height * 0.68f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(mountainGradColor, Color.Transparent),
                        center = mountainCenter,
                        radius = width * 0.22f
                    ),
                    center = mountainCenter,
                    radius = width * 0.22f
                )

                // Draw mountain peak indicator lines
                drawLine(
                    color = mountainGradColor.copy(alpha = 0.5f),
                    start = Offset(width * 0.54f, height * 0.64f),
                    end = Offset(width * 0.52f, height * 0.72f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = mountainGradColor.copy(alpha = 0.5f),
                    start = Offset(width * 0.50f, height * 0.68f),
                    end = Offset(width * 0.58f, height * 0.68f),
                    strokeWidth = 2f
                )

                // 4. Draw interactive pins
                places.forEach { place ->
                    val px = place.mapX * width
                    val py = place.mapY * height
                    val isSelected = place.id == selectedPlace?.id

                    val pinColor = if (isSelected) {
                        Color(0xFFCD6133) // Deep Terracotta Accent
                    } else {
                        when (place.category) {
                            com.example.model.PlaceCategory.BEAUTIFUL_PLACES -> Color(0xFF52B788) // Emerald
                            com.example.model.PlaceCategory.ANCIENT_PLACES -> Color(0xFFCD6133) // Ancient Red
                            com.example.model.PlaceCategory.WILDLIFE_PARKS -> Color(0xFF227093) // Ocean Safari
                        }
                    }

                    // Pulse outer aura for active pins
                    if (isSelected) {
                        drawCircle(
                            color = pinColor.copy(alpha = pulseAlpha),
                            radius = pulseRadius,
                            center = Offset(px, py)
                        )
                    }

                    // Outer halo
                    drawCircle(
                        color = Color.White,
                        radius = if (isSelected) 10f else 7f,
                        center = Offset(px, py)
                    )

                    // Core anchor
                    drawCircle(
                        color = pinColor,
                        radius = if (isSelected) 7f else 4.5f,
                        center = Offset(px, py)
                    )
                }
            }
        }
    }
}
