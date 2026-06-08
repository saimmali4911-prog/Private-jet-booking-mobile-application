package com.aureliajets.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aureliajets.ui.components.BackButton
import com.aureliajets.viewmodel.AureliaViewModel

@Composable
fun ContactUsScreen(
    viewModel: AureliaViewModel,
    onBack: () -> Unit
) {
    val user by viewModel.currentUser.collectAsState()
    val context = LocalContext.current
    val userName = user?.firstName ?: "Moazam"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE91E8C),
                        Color(0xFFF05A78),
                        Color(0xFF87CEEB)
                    )
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(top = 16.dp, start = 8.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BackButton(onClick = onBack)
                Text(
                    "Aurelia Jets",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Column(modifier = Modifier.padding(vertical = 16.dp)) {
                        Text(
                            "Hello, $userName ✈️",
                            fontSize = 18.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Text(
                            "Contact Us",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                item {
                    ContactCard(
                        icon = Icons.Default.Phone,
                        iconGradient = listOf(Color(0xFF4ADE80), Color(0xFF22C55E)),
                        label = "CALL US",
                        value = "+92-3019122671",
                        subLabel = "Tap to call & copy",
                        onClick = {
                            copyToClipboard(context, "+92-3019122671", "Number copied!")
                            try {
                                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+923019122671"))
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Could not open dialer", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }

                item {
                    ContactCard(
                        icon = Icons.Default.Email,
                        iconGradient = listOf(Color(0xFFF59E0B), Color(0xFFEF4444)),
                        label = "EMAIL US",
                        value = "queriesbyaureliajets@gmail.com",
                        subLabel = "Tap to open Gmail & copy",
                        onClick = {
                            copyToClipboard(context, "queriesbyaureliajets@gmail.com", "Email copied!")
                            try {
                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                    data = Uri.parse("mailto:queriesbyaureliajets@gmail.com")
                                }
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Could not open email app", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }

                item {
                    Text(
                        "OUR OFFICES",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                item {
                    ContactCard(
                        icon = Icons.Default.LocationOn,
                        iconGradient = listOf(Color(0xFF60A5FA), Color(0xFF2563EB)),
                        label = "🇦🇪 Dubai, UAE",
                        value = "Office 412, Business Bay Tower, Al Abraj Street, Dubai, UAE",
                        subLabel = "Tap to view on Maps",
                        onClick = {
                            Toast.makeText(context, "Opening Dubai office...", Toast.LENGTH_SHORT).show()
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Business+Bay+Tower+Dubai+UAE"))
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Could not open maps", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }

                item {
                    ContactCard(
                        icon = Icons.Default.LocationOn,
                        iconGradient = listOf(Color(0xFFA78BFA), Color(0xFF7C3AED)),
                        label = "🇵🇰 Islamabad, Pakistan",
                        value = "Suite 7, Blue Area, Jinnah Avenue, Islamabad 44000, Pakistan",
                        subLabel = "Tap to view on Maps",
                        onClick = {
                            Toast.makeText(context, "Opening Islamabad office...", Toast.LENGTH_SHORT).show()
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=Blue+Area+Jinnah+Avenue+Islamabad"))
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Could not open maps", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "✈ Aurelia Jets — Fly Beyond Boundaries",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.7f),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ContactCard(
    icon: ImageVector,
    iconGradient: List<Color>,
    label: String,
    value: String,
    subLabel: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x33FFFFFF)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Brush.linearGradient(iconGradient), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.8f))
                Text(value, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Text(subLabel, fontSize = 11.sp, color = Color.White.copy(alpha = 0.6f))
            }

            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

private fun copyToClipboard(context: Context, text: String, message: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("ContactInfo", text)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
}
