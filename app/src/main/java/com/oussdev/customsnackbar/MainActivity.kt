package com.oussdev.customsnackbar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SnackbarVisuals
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.oussdev.customsnackbar.ui.theme.CustomSnackbarTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CustomSnackbarTheme {

                val snackbarHostState = remember {
                    SnackbarHostState()
                }
                val scope = rememberCoroutineScope()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    snackbarHost = {
                        SnackbarHost(
                            hostState = snackbarHostState,
                            snackbar = {data ->
                                val visuals = data.visuals as? CustomSnackbarVisuals
                                val type = visuals?.type ?: SnackbarType.DEFAULT

                                Snackbar(
                                    snackbarData = data,
                                    shape = RoundedCornerShape(16.dp),
                                    containerColor = type.containerColor,
                                    contentColor = type.contentColor
                                )
                            }
                        )
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceAround
                    ) {
                        SnackbarType.entries.forEach { type ->
                            Button(
                                onClick = {
                                    scope.launch {
                                        snackbarHostState.currentSnackbarData?.dismiss()

                                        snackbarHostState.showCustomSnackbar(
                                            "This is a testing ${type.name} snackbar",
                                            type = type
                                        )
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = type.containerColor)
                            ) {
                                Text(
                                    type.name,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

enum class SnackbarType(
    val containerColor: Color,
    val contentColor: Color = Color.White,
) {
    SUCCESS(containerColor = Color(0xFF4CAF50)),
    ERROR(containerColor = Color(0xFFF44336)),
    WARNING(containerColor = Color(0xFFFF9800)),
    DEFAULT(containerColor = Color.DarkGray);
}

data class CustomSnackbarVisuals(
    override val message: String,
    override val actionLabel: String? = null,
    override val duration: SnackbarDuration = SnackbarDuration.Short,
    override val withDismissAction: Boolean = false,
    val type: SnackbarType = SnackbarType.DEFAULT,
) : SnackbarVisuals

suspend fun SnackbarHostState.showCustomSnackbar(
    message: String,
    type: SnackbarType = SnackbarType.DEFAULT,
    actionLabel: String? = null,
    duration: SnackbarDuration = SnackbarDuration.Short,
    withDismissAction: Boolean = false,
): SnackbarResult {
    return showSnackbar(
        CustomSnackbarVisuals(
            message = message,
            actionLabel = actionLabel,
            duration = duration,
            withDismissAction = withDismissAction,
            type = type
        )
    )
}