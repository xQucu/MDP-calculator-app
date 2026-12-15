package com.example.calculatorapp.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

@Composable
fun MainMenuScreen(
    onOpenSimple: () -> Unit,
    onOpenAdvanced: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val isLandscape = maxWidth > maxHeight
            val titleSpacing = if (isLandscape) 24.dp else 48.dp
            val buttonSpacing = if (isLandscape) 12.dp else 16.dp
            val buttonModifier = Modifier
                .widthIn(max = 400.dp)
                .fillMaxWidth()
                .height(52.dp)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = if (isLandscape) 16.dp else 24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Calculator",
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(titleSpacing))

                Button(
                    onClick = onOpenSimple,
                    modifier = buttonModifier
                ) {
                    Text("Simple", style = MaterialTheme.typography.titleMedium)
                }

                Spacer(modifier = Modifier.height(buttonSpacing))

                Button(
                    onClick = onOpenAdvanced,
                    modifier = buttonModifier
                ) {
                    Text("Advanced", style = MaterialTheme.typography.titleMedium)
                }

                Spacer(modifier = Modifier.height(buttonSpacing))

                OutlinedButton(
                    onClick = { (context as? Activity)?.finish() },
                    modifier = buttonModifier
                ) {
                    Text("Exit", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainMenuScreenPreview() {
    CalculatorAppTheme {
        MainMenuScreen(onOpenSimple = {}, onOpenAdvanced = {})
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 360)
@Composable
fun MainMenuScreenLandscapePreview() {
    CalculatorAppTheme {
        MainMenuScreen(onOpenSimple = {}, onOpenAdvanced = {})
    }
}
