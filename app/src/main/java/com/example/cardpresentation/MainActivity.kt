package com.example.cardpresentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BusinessCardApp() }
    }
}

@Composable
fun BusinessCardApp() {
    val androidGreen = Color(0xFF3DDC84)
    val surface = Color(0xFFF7F7F8)

    MaterialTheme(colorScheme = lightColorScheme(
        primary = androidGreen,
        onPrimary = Color.Black,
        surface = surface,
        onSurface = Color(0xFF101114)
    )) {
        Surface(Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surface) {
            BusinessCardScreen(
                name = "Andres Ordoñez",
                title = "Soporte TI",
                phone = "+51 956 638 771",
                social = "@refactel.me",
                email = "ares.ordonez.n@refactel.me"
            )
        }
    }
}

/** Pantalla dividida en dos secciones lógicas:
 *  1) Encabezado (logo, nombre, título)
 *  2) Contacto (teléfono, red, email)
 */
@Composable
fun BusinessCardScreen(
    name: String,
    title: String,
    phone: String,
    social: String,
    email: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        HeaderSection(name = name, title = title)
        ContactSection(phone = phone, social = social, email = email)
    }
}

@Composable
fun HeaderSection(name: String, title: String, modifier: Modifier = Modifier) {
    Card(
        modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // “Logo” (puedes reemplazar por Image si luego agregas un drawable)
            Box(
                Modifier
                    .size(120.dp)
                    .background(
                        color = Color(0x143DDC84),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = name,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF33363F),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ContactSection(phone: String, social: String, email: String, modifier: Modifier = Modifier) {
    Card(
        modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ContactRow(
                icon = Icons.Default.Phone,
                iconDescription = "Teléfono",
                text = phone
            )
            ContactRow(
                icon = Icons.Default.Email,
                iconDescription = "Usuario en redes",
                text = social
            )
            ContactRow(
                icon = Icons.Default.MailOutline,
                iconDescription = "Correo electrónico",
                text = email
            )
        }
    }
}

/** Fila de contacto con icono + texto.
 *  Usa contentDescription para accesibilidad (TalkBack).
 */
@Composable
fun ContactRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconDescription: String?,
    text: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .background(color = Color(0x0F000000), shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = iconDescription, // accesibilidad
            modifier = Modifier.size(28.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewBusinessCard() {
    BusinessCardApp()
}
