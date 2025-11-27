package duran.josue.imc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import duran.josue.imc.components.CardparaAltura
import duran.josue.imc.components.CardparaPeso
import duran.josue.imc.ui.theme.ImcTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImcTheme {
                ImcComposable()
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ImcComposable(modifier: Modifier = Modifier) {
    var peso by remember { mutableIntStateOf(80) }
    var altura by remember { mutableIntStateOf(180) }
    var imc by remember { mutableDoubleStateOf(0.0) }

    val onIncrementPeso: () -> Unit = { peso++ }
    val onDecrementPeso: () -> Unit = { peso-- }
    val onIncrementAltura: () -> Unit = { altura++ }
    val onDecrementAltura: () -> Unit = { altura-- }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            Modifier.fillMaxWidth().weight(2f),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Top
        )
        {
            CardparaPeso(
                peso = peso,
                onIncrementPeso = onIncrementPeso,
                onDecrementPeso = onDecrementPeso
            )
            CardparaAltura(
                altura = altura,
                onIncrementAltura = onIncrementAltura,
                onDecrementAltura = onDecrementAltura
            )
        }
        Column(
            Modifier.fillMaxWidth().weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Tu IMC es:", fontSize = 20.sp)
            if (imc > 0) {
                Text(
                    text = imc.toString(),
                    fontSize = 40.sp,

                )
            } else {
                Text(text = "0.0", fontSize = 40.sp)
            }
        }
        Column(Modifier.fillMaxWidth().weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = {
                    val alturaMts = altura.toDouble() / 100
                    imc = peso.toDouble() / (alturaMts * alturaMts)
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Calcular")
            }
            //volver a los valores predeterminados
            Button(
                onClick = {
                    peso = 80
                    altura = 180
                    imc = 0.0
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Limpiar")
            }
        }
    }
}