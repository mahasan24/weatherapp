package com.example.weatherapp.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.weatherapp.R
import com.example.weatherapp.ui.theme.BluePrimary
import com.example.weatherapp.ui.theme.WhiteBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(navController: NavController) {
    TopAppBar(
        title = {
            Text(text = stringResource(R.string.main_screen_title))
        },
        actions = {
            IconButton(onClick = { navController.navigate("info") }) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = stringResource(R.string.nav_info)
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BluePrimary,
            titleContentColor = WhiteBackground,
            actionIconContentColor = WhiteBackground
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoTopBar(navController: NavController) {
    TopAppBar(
        title = {
            Text(text = stringResource(R.string.info_screen_title))
        },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                @Suppress("DEPRECATION")
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = stringResource(R.string.nav_back),
                    tint = WhiteBackground
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = BluePrimary,
            titleContentColor = WhiteBackground,
            navigationIconContentColor = WhiteBackground
        )
    )
}