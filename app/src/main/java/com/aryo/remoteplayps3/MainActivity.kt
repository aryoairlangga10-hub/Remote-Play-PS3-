
package com.aryo.remoteplayps3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

private val Bg = Color(0xFF070B13)
private val Neon = Color(0xFF20C8FF)
private val Panel = Color(0xFF142235)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = 5894
        setContent {
            MaterialTheme {
                RemoteScreen()
            }
        }
    }
}

@Composable
fun RemoteScreen() {
    var status by remember {
        mutableStateOf("PS3 belum terhubung")
    }

    Row(
        Modifier.fillMaxSize()
            .background(Bg)
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            Modifier.weight(1.2f).fillMaxHeight()
        ) {
            Text(
                "PS3 REMOTE PLAY",
                color = Neon,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            Box(
                Modifier.weight(1f).fillMaxWidth()
                    .background(Color.Black, RoundedCornerShape(14.dp))
                    .border(1.dp, Neon, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("LAYAR STREAMING", color = Neon)
                    Text(status, color = Color.White)
                }
            }

            Text(
                "Remote Play Prototype",
                color = Color.LightGray,
                fontSize = 10.sp
            )
        }

        Column(
            Modifier.weight(1f).fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PadButton("SELECT") { status = "SELECT ditekan" }
                PadButton("PS") { status = "Tombol PS ditekan" }
                PadButton("START") { status = "START ditekan" }
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PadButton("▲") { status = "Atas" }
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        PadButton("◀") { status = "Kiri" }
                        PadButton("▶") { status = "Kanan" }
                    }
                    PadButton("▼") { status = "Bawah" }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PadButton("△") { status = "Segitiga" }
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        PadButton("□") { status = "Kotak" }
                        PadButton("○") { status = "Lingkaran" }
                    }
                    PadButton("×") { status = "Silang" }
                }
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        PadButton("L1") { status = "L1" }
                        PadButton("L2") { status = "L2" }
                    }
                    Stick("L") { status = "Analog kiri" }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        PadButton("R1") { status = "R1" }
                        PadButton("R2") { status = "R2" }
                    }
                    Stick("R") { status = "Analog kanan" }
                }
            }
        }
    }
}

@Composable
fun PadButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Panel,
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(label, fontSize = 12.sp)
    }
}

@Composable
fun Stick(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(76.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Panel,
            contentColor = Neon
        )
    ) {
        Text(label, fontSize = 20.sp)
    }
}
