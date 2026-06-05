package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TravelData
import com.example.model.TravelPlace

enum class ExplorerTab(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    EXPLORE("Explore", Icons.Default.Explore),
    MAP("Interactive Map", Icons.Default.Map),
    TUNNEL_TOUR("Virtual Tours", Icons.Default.DirectionsRun),
    TOOLKIT("Traveller Kit", Icons.Default.HomeRepairService)
}

@Composable
fun MainLayout(
    modifier: Modifier = Modifier
) {
    var activeTab by remember { mutableStateOf(ExplorerTab.EXPLORE) }
    var selectedPlace by remember { mutableStateOf<TravelPlace?>(null) }
    var isViewingWalkingTour by remember { mutableStateOf(false) }
    val bookmarkedPlaceIds = remember { mutableStateOf(setOf<String>()) }

    val onToggleBookmark: (String) -> Unit = { placeId ->
        val current = bookmarkedPlaceIds.value
        bookmarkedPlaceIds.value = if (current.contains(placeId)) {
            current - placeId
        } else {
            current + placeId
        }
    }

    // Full screen overlays takes priority
    if (isViewingWalkingTour && selectedPlace != null) {
        VirtualTour(
            place = selectedPlace!!,
            onBack = { isViewingWalkingTour = false }
        )
    } else if (selectedPlace != null) {
        PlaceDetailView(
            place = selectedPlace!!,
            onBack = { selectedPlace = null },
            onLaunchTour = { isViewingWalkingTour = true }
        )
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar(
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    ExplorerTab.values().forEach { tab ->
                        val isSelected = activeTab == tab
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { activeTab = tab },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.title,
                                    tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            },
                            label = {
                                Text(
                                    text = tab.title,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        )
                    }
                }
            },
            containerColor = MaterialTheme.colorScheme.background,
            modifier = modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (activeTab) {
                    ExplorerTab.EXPLORE -> {
                        ExploreTab(
                            onPlaceSelected = { selectedPlace = it },
                            bookmarkedPlaceIds = bookmarkedPlaceIds.value,
                            onToggleBookmark = onToggleBookmark
                        )
                    }
                    ExplorerTab.MAP -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .verticalScroll(androidx.compose.foundation.rememberScrollState())
                        ) {
                            Text(
                                text = "Ceylon Atlas",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "High-fidelity topological scale of key destinations in Sri Lanka",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            CeylonMap(
                                selectedPlace = selectedPlace,
                                onSelectedPlaceChange = { selectedPlace = it },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    ExplorerTab.TUNNEL_TOUR -> {
                        // Quick lists to launch virtual tours from directly
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp),
                            contentPadding = PaddingValues(bottom = 80.dp)
                        ) {
                            item {
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "360° Scenic Walks",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Virtual hands-free exploration journeys",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(20.dp))
                            }

                            items(TravelData.places) { place ->
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clickable {
                                            selectedPlace = place
                                            isViewingWalkingTour = true
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(60.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                        ) {
                                            androidx.compose.foundation.Image(
                                                painter = coil.compose.rememberAsyncImagePainter(model = place.imagePaths.first()),
                                                contentDescription = place.name,
                                                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                                                modifier = Modifier.fillMaxSize()
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = place.name,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 15.sp,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "${place.virtualWalkthroughPath.size} walkthrough step points",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }

                                        Button(
                                            onClick = {
                                                selectedPlace = place
                                                isViewingWalkingTour = true
                                            },
                                            shape = RoundedCornerShape(50.dp),
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                                contentColor = MaterialTheme.colorScheme.primary
                                            ),
                                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 2.dp),
                                            modifier = Modifier.height(32.dp)
                                        ) {
                                            Text("Walk Tour", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ExplorerTab.TOOLKIT -> {
                        TravellerKit()
                    }
                }
            }
        }
    }
}
