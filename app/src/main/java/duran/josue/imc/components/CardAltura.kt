package duran.josue.imc.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp







@Composable
fun CardparaAltura(altura: Int= 100, onIncrementAltura:()-> Unit,onDecrementAltura:()-> Unit){
    OutlinedCard(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        border = BorderStroke(width = 1.dp, Color.Black),
        modifier = Modifier.size(width = 200.dp, height = 200.dp)
    ){
        Row(modifier = Modifier.fillMaxSize()){
            Box(modifier = Modifier.fillMaxSize().weight(1f),
                contentAlignment = Alignment.Center){
                IconButton(onClick = onDecrementAltura) {
                    Icon(Icons.AutoMirrored.Outlined.KeyboardArrowLeft, contentDescription = null)
                }
            }
            Box(modifier = Modifier.fillMaxSize().weight(2f),
                contentAlignment = Alignment.Center){
                Row(Modifier.fillMaxSize(), horizontalArrangement = Arrangement.Center, Alignment.CenterVertically)
                {
                    Text(text = altura.toString(), fontSize = 40.sp)
                    Text(text = "cm", fontSize = 15.sp)
                }
            }
            Box(modifier = Modifier.fillMaxSize().weight(1f),
                contentAlignment = Alignment.Center){
                IconButton(onClick = onIncrementAltura) {
                    Icon(Icons.Default.Add, contentDescription = null)
                }
            }
        }
    }
}