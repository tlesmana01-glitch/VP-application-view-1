package com.example.myapplication3

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*


@Composable
fun CustomDisplaySearchBar(
    displayText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(65.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(6.dp)
            ),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "Menu",
                tint = Color.Gray,
                modifier = Modifier.size(26.dp)
            )

            Text(
                text = displayText,
                style = TextStyle(
                    fontSize = 20.sp,
                    color = Color.DarkGray
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            )

            Icon(
                imageVector = Icons.Filled.Mic,
                contentDescription = "Voice Search",
                tint = Color.Gray,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
fun StaticTabs() {
    var selectedTab by remember { mutableStateOf(0) } // 0 = first, 1 = second

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A7F38)),
    ) {
        TabItem(
            text = "APPS & GAMES",
            selected = selectedTab == 0,
            onClick = { selectedTab = 0 }
        )
        TabItem(
            text = "MOVIES, MUSIC, BOOKS",
            selected = selectedTab == 1,
            onClick = { selectedTab = 1 }
        )
    }
}

@Composable
fun TabItem(text: String, selected: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .height(3.dp)
                .fillMaxWidth(0.4f) // indicator line = 40% of tab width
                .background(if (selected) Color.White else Color.Transparent)
        )
    }
}

data class Game(val name: String, val price: String, val imageRes: Int)

val recommendedGames = listOf(
    Game("Suit", "FREE", R.drawable.bluesuit),
    Game("Big Hunter", "FREE", R.drawable.bighunter),
    Game("Real Duck", "FREE", R.drawable.ducksimulator),
    Game("I'm innnocent", "FREE", R.drawable.innocent),
    Game("Suit", "FREE", R.drawable.bluesuit),
    Game("Big Hunter", "FREE", R.drawable.bighunter),
    Game("Real Duck", "FREE", R.drawable.ducksimulator),
    Game("I'm innnocent", "FREE", R.drawable.innocent),
)

val newGames = listOf(
    Game("BIG BACK", "PAID", R.drawable.bigback),
    Game("MEMEME", "PAID", R.drawable.meme),
    Game("Pls Pay Attention", "FREE", R.drawable.bunnyfighter),
    Game("Cookie Kittens", "PAID", R.drawable.cookiekittens),
    Game("Card Battle", "FREE", R.drawable.fruitmonsters),
    Game("BIG BACK", "PAID", R.drawable.bigback),
    Game("MEMEME", "PAID", R.drawable.meme),
)

val popularGames = listOf(
    Game("Fishy", "FREE", R.drawable.fishingmania),
    Game("Monster Run", "FREE", R.drawable.fruitmonsters),
    Game("Zoos 2", "FREE", R.drawable.moodeng),
    Game("Sky Garden", "FREE", R.drawable.skygarden),
    Game("Hungry Cats", "FREE", R.drawable.hungrycats),
    Game("Fishy", "FREE", R.drawable.fishingmania),
    Game("Monster Run", "FREE", R.drawable.fruitmonsters),
)

val categories = listOf("TOP CHARTS", "ACTION", "PUZZLE", "ADVENTURE", "SPORTS", "RPG", "CASUAL")

@Composable
fun SectionTitle(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(text = "MORE", fontSize = 14.sp, color = Color(0xFF34A853), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun GameCard(game: Game) {
    Column(
        modifier = Modifier
            .padding(8.dp)
            .width(100.dp)
            .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = game.imageRes),
            contentDescription = game.name,
            modifier = Modifier
                .size(60.dp)
                .background(Color.LightGray, CircleShape) // circular icon
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(game.name, fontSize = 14.sp, maxLines = 1)
        Text(game.price, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun CategoryRow() {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        items(categories) { cat ->
            Box(
                modifier = Modifier
                    .padding(horizontal = 6.dp, vertical = 4.dp)
                    .background(Color(0xFF1A7F38), RoundedCornerShape(50))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(text = cat, color = Color.White, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun GameSection(title: String, games: List<Game>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SectionTitle(title)
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        ) {
            items(games) { game ->
                GameCard(game)
            }
        }
    }
}

@Composable
fun BoogleDisplay() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(142.dp)
                .background(Color(0xFF34A853))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 20.dp, end = 20.dp),
                contentAlignment = Alignment.TopCenter
            ) {
                CustomDisplaySearchBar("Boogle Play")
            }
        }

        StaticTabs()

        CategoryRow()

        Spacer(modifier = Modifier.height(8.dp))

        // Game Sections
        GameSection("Recommended for You", recommendedGames)
        GameSection("New & Updated Games", newGames)
        GameSection("Popular Games", popularGames)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewBoogle() {
    BoogleDisplay()
}
