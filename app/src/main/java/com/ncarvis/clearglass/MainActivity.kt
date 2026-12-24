package com.ncarvis.clearglass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT
        setContent { MaterialTheme { ClearGlassScreen() } }
    }
}

private data class DockItem(val label: String, val icon: ImageVector)

@Composable
private fun ClearGlassScreen() {
    val items = listOf(
        DockItem("Chats", Icons.Rounded.ChatBubbleOutline),
        DockItem("People", Icons.Rounded.Groups),
        DockItem("Calls", Icons.Rounded.Call),
        DockItem("Settings", Icons.Rounded.Settings)
    )
    var selected by remember { mutableIntStateOf(0) }
    val background = Brush.linearGradient(
        listOf(Color(0xFF102522), Color(0xFF34534B), Color(0xFF8B6046), Color(0xFF182725))
    )

    Box(Modifier.fillMaxSize().background(background)) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.radialGradient(
                    colors = listOf(Color(0x88E9A06A), Color.Transparent),
                    center = androidx.compose.ui.geometry.Offset(900f, 1500f),
                    radius = 1000f
                )
            )
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 26.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("INTERFACE STUDY / 01", color = Color.White.copy(.75f), fontSize = 11.sp, letterSpacing = 1.5.sp)
                Text("CLEAR GLASS", color = Color.White.copy(.75f), fontSize = 11.sp, letterSpacing = 1.5.sp)
            }
            Column {
                Text(
                    "Light.\nDepth.\nClarity.",
                    color = Color.White,
                    fontSize = 58.sp,
                    lineHeight = 58.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = (-3).sp
                )
                Spacer(Modifier.size(18.dp))
                Text(
                    "A transparent dock concept with soft highlights, rounded glass surfaces and a calm layered backdrop.",
                    color = Color.White.copy(.78f),
                    fontSize = 16.sp,
                    lineHeight = 24.sp
                )
            }
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(Color.White.copy(.27f), Color.White.copy(.10f), Color.Black.copy(.10f))
                            )
                        )
                        .border(1.dp, Color.White.copy(.42f), RoundedCornerShape(30.dp))
                        .padding(horizontal = 11.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items.forEachIndexed { index, item ->
                        DockButton(item, selected == index) { selected = index }
                    }
                }
                Spacer(Modifier.size(12.dp))
                Text("${items[selected].label} selected", color = Color.White.copy(.72f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun DockButton(item: DockItem, selected: Boolean, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            modifier = Modifier.size(57.dp),
            shape = RoundedCornerShape(19.dp),
            color = if (selected) Color.White.copy(.30f) else Color.White.copy(.15f),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color.White.copy(if (selected) .55f else .27f)
            ),
            shadowElevation = if (selected) 7.dp else 1.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(item.icon, contentDescription = item.label, tint = Color.White, modifier = Modifier.size(25.dp))
            }
        }
        Spacer(Modifier.size(5.dp))
        Text(item.label, color = Color.White.copy(.85f), fontSize = 10.sp)
    }
}
