package com.example.avatarprofile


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


data class FaceComponent(
    val name: String,
    val resourceId: Int,
    val isVisible: MutableState<Boolean> = mutableStateOf(true)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    val faceComponents = remember {
        listOf(
            FaceComponent("Brow", R.drawable.face_0001), // Alis
            FaceComponent("Eye", R.drawable.face_0003),  // Mata
            FaceComponent("Nose", R.drawable.face_0002), // Hidung
            FaceComponent("Mouth", R.drawable.face_0000) // Mulut
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AvatarApp") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63),
                    titleContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFFFEBEE)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.face_0004),
                    contentDescription = "Base Face",
                    modifier = Modifier.fillMaxWidth().align(Alignment.Center)
                )

                faceComponents.forEach { component ->
                    if (component.isVisible.value) {


                        val offsetModifier = when (component.name) {
                            "Brow" -> Modifier.offset(y = (-50).dp)
                            "Eye" -> Modifier.offset(y = (-10).dp)
                            "Nose" -> Modifier.offset(y = 35.dp)
                            "Mouth" -> Modifier.offset(y = 85.dp)
                            else -> Modifier
                        }

                        Image(
                            painter = painterResource(id = component.resourceId),
                            contentDescription = component.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .align(Alignment.Center)
                                .then(offsetModifier)
                        )
                    }
                }
            }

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

@Composable
fun AvatarCheckbox(component: FaceComponent) {
    val isChecked by component.isVisible

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = { isCheckedNew ->
                component.isVisible.value = isCheckedNew
            }
        )
        Text(text = component.name)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAvatarScreen() {
    MaterialTheme {
        AvatarScreen()
    }
}