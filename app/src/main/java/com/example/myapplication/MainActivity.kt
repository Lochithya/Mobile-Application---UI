package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButtonDefaults.borderStroke
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                ArticleCardPreview()
            }
        }
    }
}


@Preview(showBackground = true)                   //  let's you see this composable in Android Studio Preview
@Composable
fun PreviewCard(){
    ArticleCardPreview() ;
}

@Composable
fun ArticleCardPreview(){
    ArticleCard(
        category = "Tech",                                          // parameter passed for the function
        title = "The Future of Urban \nLiving",
        author = "Sarah Chen",
        readTime = "8 min read"
    )
}

@Composable
fun ArticleCard(
    modifier: Modifier = Modifier,
    category: String,
    title: String,
    author: String,
    readTime: String
) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(10.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // Background image
            AsyncImage(
                model = R.drawable.urban_city,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            // Gradient overlay for readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
                        )
                    )
            )

            // Top pager indicator
            Row(
                modifier = Modifier
                    .padding(top = 80.dp )
                    .align(Alignment.TopCenter),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(5.dp)
                        .background(Color(0xFFCDAA00), RoundedCornerShape(3.dp))
                )
                repeat(3) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(Color.LightGray, CircleShape)
                    )
                }
            }

            // Bottom content
            Column(
                modifier = Modifier
                    .padding(top = 600.dp , start = 30.dp)
            ) {

                // Category tag
                Box(
                    modifier = Modifier
                        .background(
                            Color(0xFFF1C40F).copy(alpha = .4f),
                            RoundedCornerShape(20.dp)
                        )
                        .border(borderStroke(Color(0xFFF1C40F),1.dp) , shape= RoundedCornerShape(20.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                        .padding(start = 15.dp)
                        .width(70.dp)
                ) {
                    Text(
                        text = category.uppercase(),
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Yellow.copy(alpha=0.7f),
                        style = MaterialTheme.typography.labelMedium

                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Title
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 40.sp,
                    lineHeight = 40.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Author + Read time
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.profile),
                        contentDescription = "Profile Icon",
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "  "+author,
                        color = Color.White.copy(alpha=0.7f),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.width(25.dp))


                    Image(
                        painter = painterResource(id = R.drawable.clock),
                        contentDescription = "Profile Icon",
                        modifier = Modifier.size(20.dp).border(1.5.dp,Color.White,CircleShape),
                        colorFilter = ColorFilter.tint(Color.White),

                    )
                    Text(
                        text = "  "+readTime,
                        color = Color.White.copy(alpha =0.7f),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyMedium ,

                    )
                }

            }
            Box(
                modifier = Modifier.align(Alignment.BottomStart)
            ){
                NavigationBar(
                    containerColor = Color.Black,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(128.dp)
                        .drawBehind {
                            drawLine(
                                color = Color.Gray,
                                start = Offset(0f, 0f),
                                end = Offset(size.width,0f)
                                , strokeWidth = 1.dp.toPx()
                            )
                        }
                ){
                    NavigationBarItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.newspaper),
                                contentDescription = "Profile Icon",
                                modifier = Modifier.size(29.dp),
                                colorFilter = ColorFilter.tint(Color.White),

                                )
                        },
                        label = { Text("NEWS", color = Color.White.copy(alpha=0.7f),fontSize=16.sp) },
                        selected = false,
                        onClick = { /* Handle navigation */ },
                        alwaysShowLabel = true
                    )
                    NavigationBarItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.speaker),
                                contentDescription = "Profile Icon",
                                modifier = Modifier.size(28.dp),
                                colorFilter = ColorFilter.tint(Color.White),

                                )
                        },
                        label = { Text("PROMOS", color = Color.White.copy(alpha=0.7f),fontSize=16.sp) },
                        selected = false,
                        onClick = { /* Handle navigation */ },
                        alwaysShowLabel = true
                    )
                    NavigationBarItem(
                        icon = {
                            Image(
                                painter = painterResource(id = R.drawable.settings),
                                contentDescription = "Profile Icon",
                                modifier = Modifier.size(28.dp),
                                colorFilter = ColorFilter.tint(Color.White),

                                )
                        },
                        label = { Text("SETTINGS", color = Color.White.copy(alpha=0.7f),fontSize=16.sp) },
                        selected = false,
                        onClick = { /* Handle navigation */ },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    }
}


