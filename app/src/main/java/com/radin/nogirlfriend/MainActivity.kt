package com.radin.nogirlfriend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(18, 8, 18)
        window.navigationBarColor = android.graphics.Color.rgb(18, 8, 18)
        setContent { NoGirlfriendApp() }
    }
}

@Composable
fun NoGirlfriendApp() {
    val messages = listOf(
        "تو هیچ‌وقت نمی‌تونی دوست دختر پیدا کنی 🤣",
        "داداش اول از همه از تخت بیا پایین 😂",
        "حتی الگوریتم هم برات امیدی نداره 💀",
        "شانس تو الان روی حالت پروازه ✈️",
        "وضعیت: سینگلِ افسانه‌ای 🗿",
        "قلبت فعلاً در حالت تعمیراته ❤️‍🩹",
        "کائنات پیام تو رو دریافت کرد... رد کرد 😭",
        "یه بار دیگه امتحان کن؛ شاید معجزه شد!"
    )
    var message by remember { mutableStateOf(messages.first()) }
    var tries by remember { mutableIntStateOf(0) }
    val haptic = LocalHapticFeedback.current
    val pulse = rememberInfiniteTransition(label = "pulse")
    val scale by pulse.animateFloat(0.985f, 1.025f, infiniteRepeatable(tween(1100), RepeatMode.Reverse), label = "scale")

    MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFFFF355D), background = Color(0xFF120812))) {
        Box(
            Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF21091D), Color(0xFF100B1C), Color(0xFF080A12)))).padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(22.dp)) {
                Text("💔", fontSize = 66.sp, modifier = Modifier.scale(scale))
                Text("NO-GIRLFRIEND", color = Color(0xFFFF4568), fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp, textAlign = TextAlign.Center)
                Text("سامانه‌ی تشخیص وضعیت عاطفی", color = Color(0xFFBBAABF), fontSize = 13.sp)
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF241728)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
                ) {
                    Column(Modifier.fillMaxWidth().padding(26.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(18.dp)) {
                        Text("نتیجه‌ی بررسی:", color = Color(0xFFFFA0B1), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Text(message, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center, lineHeight = 34.sp)
                        Text("تعداد تلاش‌ها: $tries", color = Color(0xFFBDAFC2), fontSize = 12.sp)
                    }
                }
                Button(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        message = messages.filter { it != message }.random()
                        tries++
                    },
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF355D))
                ) {
                    Text("دوباره تلاش کن 😏", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Text("⚠️ این برنامه صرفاً برای خنده ساخته شده!", color = Color(0xFF8F8295), fontSize = 11.sp, textAlign = TextAlign.Center)
            }
        }
    }
}
