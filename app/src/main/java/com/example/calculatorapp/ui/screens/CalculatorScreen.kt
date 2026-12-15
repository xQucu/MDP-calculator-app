package com.example.calculatorapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calculatorapp.ui.theme.CalculatorAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    isAdvanced: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (isAdvanced) "Advanced Calculator" else "Simple Calculator")
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text(
                            text = "←",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val isLandscape = maxWidth > maxHeight
            val outerPadding = if (isLandscape) 12.dp else 16.dp
            val spacing = if (isLandscape) 12.dp else 16.dp

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(outerPadding),
                verticalArrangement = Arrangement.spacedBy(spacing)
            ) {
                if (isLandscape) {
                    DisplayPane(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.28f)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.72f),
                        horizontalArrangement = Arrangement.spacedBy(spacing)
                    ) {
                        if (isAdvanced) {
                            AdvancedButtonsPane(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .weight(0.45f)
                            )
                        }
                        KeypadPane(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(if (isAdvanced) 0.55f else 1f)
                        )
                    }
                } else {
                    if (isAdvanced) {
                        DisplayPane(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(0.24f)
                        )
                        AdvancedButtonsPane(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(0.26f)
                        )
                        KeypadPane(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(0.50f)
                        )
                    } else {
                        DisplayPane(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(0.30f)
                        )
                        KeypadPane(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(0.70f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DisplayPane(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        Text(
            text = "0",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun AdvancedButtonsPane(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.tertiary,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Advanced Buttons Pane",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onTertiaryContainer,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun KeypadPane(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Main Calculator View / Keypad Area",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SimpleCalculatorViewPreview() {
    CalculatorAppTheme {
        CalculatorScreen(isAdvanced = false, onBack = {})
    }
}

@Preview(showBackground = true)
@Composable
fun AdvancedCalculatorViewPreview() {
    CalculatorAppTheme {
        CalculatorScreen(isAdvanced = true, onBack = {})
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 360)
@Composable
fun SimpleCalculatorLandscapePreview() {
    CalculatorAppTheme {
        CalculatorScreen(isAdvanced = false, onBack = {})
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 360)
@Composable
fun AdvancedCalculatorLandscapePreview() {
    CalculatorAppTheme {
        CalculatorScreen(isAdvanced = true, onBack = {})
    }
}