package com.example.avatarprofile

// Avatar.kt
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color


/**
 * Data class untuk merepresentasikan komponen wajah dan status visibilitasnya.
 */
data class FaceComponent(
    val name: String,
    val resourceId: Int,
    val isVisible: MutableState<Boolean> = mutableStateOf(true)
)

/**
 * Composable utama untuk layar Avatar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    // Definisikan komponen-komponen wajah yang dapat di-toggle
    val faceComponents = remember {
        listOf(
            FaceComponent("Brow", R.drawable.face_0001), // Alis
            FaceComponent("Eye", R.drawable.face_0003),  // Mata
            FaceComponent("Nose", R.drawable.face_0002), // Hidung
            FaceComponent("Mouth", R.drawable.face_0000) // Mulut
        )
    }

    // Gunakan Scaffold untuk struktur dasar UI (AppBar dan Konten)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63), // Warna pink TopBar
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFFFEBEE) // Background warna pink muda
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Penting agar konten tidak tertutup TopBar
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Area Avatar (Box untuk menumpuk semua komponen)
            Box(
                modifier = Modifier
                    .weight(1f) // Mengambil sisa ruang vertikal
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                // Base face/head (Komponen dasar yang selalu terlihat)
                Image(
                    painter = painterResource(id = R.drawable.face_0004),
                    contentDescription = "Base Face",
                    modifier = Modifier.fillMaxWidth().align(Alignment.Center)
                )

                // Komponen wajah yang dapat di-toggle (layer di atas base face)
                faceComponents.forEach { component ->
                    if (component.isVisible.value) {

                        // Tentukan offset spesifik untuk setiap komponen
                        val offsetModifier = when (component.name) {
                            "Brow" -> Modifier.offset(y = (-50).dp) // Alis perlu digeser paling tinggi
                            "Eye" -> Modifier.offset(y = (-10).dp)  // Mata digeser lebih ke atas
                            "Nose" -> Modifier.offset(y = 35.dp)    // Hidung digeser sedikit ke bawah
                            "Mouth" -> Modifier.offset(y = 85.dp)   // Mulut digeser paling bawah
                            else -> Modifier
                        }

                        Image(
                            painter = painterResource(id = component.resourceId),
                            contentDescription = component.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.Center)
                                .then(offsetModifier) // Terapkan offset di sini
                        )
                    }
                }
            }


            // 4. Checkbox Widget Bar (Row)
            // Diposisikan di bagian bawah
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .background(Color.White, shape = MaterialTheme.shapes.small)
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                faceComponents.forEach { component ->
                    AvatarCheckbox(component)
                }
            }
        }
    }
}

/**
 * Composable untuk Checkbox tunggal (termasuk label).
 */
@Composable
fun AvatarCheckbox(component: FaceComponent) {
    val isChecked by component.isVisible

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Checkbox hanya berfungsi sebagai toggle, gaya disederhanakan
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isCheckedNew ->
                component.isVisible.value = isCheckedNew
            }
        )
        Text(text = component.name)
    }
}

// Tambahkan Preview
@Preview(showBackground = true)
@Composable
fun PreviewAvatarScreen() {
    // Sesuaikan dengan nama tema aplikasi Anda
    // Misalnya: AvatarProfileTheme
    MaterialTheme {
        AvatarScreen()
    }
}