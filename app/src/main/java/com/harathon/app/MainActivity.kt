package com.harathon.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DeepGreen = Color(0xFF123B2A)
private val Gold = Color(0xFFC6A45B)
private val Page = Color(0xFFF7F7F3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HarathonApp() }
    }
}

@Composable
fun HarathonApp() {
    MaterialTheme(colorScheme = lightColorScheme(
        primary = DeepGreen,
        secondary = Gold,
        background = Page,
        surface = Color.White
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Page).padding(18.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text("حَرْثُون", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = DeepGreen)
            Text("دفتر التاجر اليمني", color = Color.DarkGray, fontSize = 15.sp)
            Spacer(Modifier.height(22.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DeepGreen),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.End) {
                    Text("ملخص الحسابات", color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text("مرحباً بك", color = Gold, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("ابدأ بإضافة العملاء وتسجيل عملياتك", color = Color.White)
                }
            }
            Spacer(Modifier.height(20.dp))
            Text("الأقسام الرئيسية", color = DeepGreen, fontWeight = FontWeight.Bold, fontSize = 19.sp)
            Spacer(Modifier.height(10.dp))
            val sections = listOf("العملاء", "الموردون", "الفواتير", "السندات", "الصندوق", "التقارير", "استيراد البيانات", "الإعدادات")
            LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(sections) { section ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(92.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Box(Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.CenterEnd) {
                            Text(section, color = DeepGreen, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                        }
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text("تصميم وبرمجة حارث الجعشني", color = Color.Gray, fontSize = 11.sp)
        }
    }
}
