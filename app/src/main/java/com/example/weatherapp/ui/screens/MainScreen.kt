package com.example.weatherapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.weatherapp.R
import com.example.weatherapp.ui.components.MainTopBar
import com.example.weatherapp.ui.components.WeatherCard
import com.example.weatherapp.ui.theme.BluePrimary
import com.example.weatherapp.ui.theme.ErrorRed
import com.example.weatherapp.viewmodel.WeatherUiState
import com.example.weatherapp.viewmodel.WeatherViewModel

@Composable
fun MainScreen(navController: NavController, viewModel: WeatherViewModel) {
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = { MainTopBar(navController = navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // City input field
            OutlinedTextField(
                value = viewModel.cityInput,
                onValueChange = { viewModel.onCityInputChange(it) },
                label = { Text(stringResource(R.string.search_hint)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        focusManager.clearFocus()
                        viewModel.fetchWeather()
                    }
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Search button
            Button(
                onClick = {
                    focusManager.clearFocus()
                    viewModel.fetchWeather()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
            ) {
                Text(text = stringResource(R.string.search_button))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // UI state handling
            when (val state = viewModel.uiState) {
                is WeatherUiState.Idle -> {
                    // Nothing shown initially
                }
                is WeatherUiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(48.dp),
                                color = BluePrimary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = stringResource(R.string.loading_message))
                        }
                    }
                }
                is WeatherUiState.Success -> {
                    WeatherCard(weather = state.data)
                }
                is WeatherUiState.Error -> {
                    Text(
                        text = state.message,
                        color = ErrorRed,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}