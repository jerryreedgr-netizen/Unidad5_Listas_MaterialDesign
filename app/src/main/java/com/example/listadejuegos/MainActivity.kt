package com.example.listadejuegos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.listadejuegos.ui.theme.ListaDeJuegosTheme

data class Game(
    val title: String,
    val platform: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ListaDeJuegosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameListScreen()
                }
            }
        }
    }
}

@Composable
fun GameListScreen() {

    val games = listOf(
        Game("Minecraft", "PC / Mobile", R.drawable.minecraft),
        Game("Fortnite", "Multiplatform", R.drawable.fortnite),
        Game("GTA V", "PC / PlayStation", R.drawable.gta5),
        Game("The Legend of Zelda", "Nintendo Switch", R.drawable.zelda),
        Game("FIFA 25", "PlayStation / Xbox", R.drawable.fifa),
        Game("Halo Infinite", "Xbox / PC", R.drawable.halo),
        Game("Super Mario Bros", "Nintendo Switch", R.drawable.mario),
        Game("Call of Duty", "PC / Consoles", R.drawable.cod),
        Game("Among Us", "Mobile / PC", R.drawable.amongus),
        Game("Valorant", "PC", R.drawable.valorant)
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(games) { game ->
            GameCard(game)
        }
    }
}

@Composable
fun GameCard(game: Game) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = game.title,

                modifier = Modifier
                    .size(100.dp),

                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = game.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = game.platform,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}