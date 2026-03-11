package com.example.weatherapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Water
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.model.WeatherResponse
import com.example.weatherapp.ui.theme.AccentOrange
import com.example.weatherapp.ui.theme.BluePrimary
import com.example.weatherapp.ui.theme.CardBackground
import com.example.weatherapp.ui.theme.TextSecondary

@Composable
fun WeatherCard(weather: WeatherResponse) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "${weather.name}, ${weather.sys.country}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = BluePrimary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = weather.weather.firstOrNull()?.description?.replaceFirstChar { it.uppercase() } ?: "",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${weather.main.temp.toInt()}${stringResource(R.string.degrees_celsius)}",
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = AccentOrange
            )

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                WeatherDetailItem(
                    icon = { Icon(Icons.Default.Thermostat, contentDescription = null, tint = BluePrimary, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.feels_like_label),
                    value = "${weather.main.feelsLike.toInt()}${stringResource(R.string.degrees_celsius)}"
                )
                WeatherDetailItem(
                    icon = { Icon(Icons.Default.Water, contentDescription = null, tint = BluePrimary, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.humidity_label),
                    value = "${weather.main.humidity}${stringResource(R.string.percent_symbol)}"
                )
                WeatherDetailItem(
                    icon = { Icon(Icons.Default.Air, contentDescription = null, tint = BluePrimary, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.wind_label),
                    value = "${weather.wind.speed} ${stringResource(R.string.wind_unit)}"
                )
            }
        }
    }
}

@Composable
fun WeatherDetailItem(
    icon: @Composable () -> Unit,
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        icon()
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, style = MaterialTheme.typography.bodyMedium, fontSize = 11.sp)
        Text(text = value, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    }
}