package com.example.weatherapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.model.WeatherResponse
import com.example.weatherapp.network.WeatherApi
import kotlinx.coroutines.launch

// Represents all possible UI states
sealed class WeatherUiState {
    object Idle : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val data: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {

    var uiState: WeatherUiState by mutableStateOf(WeatherUiState.Idle)
        private set

    var cityInput: String by mutableStateOf("")
        private set

    fun onCityInputChange(value: String) {
        cityInput = value
    }

    fun fetchWeather() {
        if (cityInput.isBlank()) return

        uiState = WeatherUiState.Loading

        viewModelScope.launch {
            try {
                val result = WeatherApi.getInstance().getWeather(city = cityInput.trim())
                uiState = WeatherUiState.Success(result)
            } catch (e: Exception) {
                uiState = WeatherUiState.Error(
                    "Could not fetch weather. Please check city name or your connection."
                )
            }
        }
    }
}