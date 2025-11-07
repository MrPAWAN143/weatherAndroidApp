package com.example.api

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.example.api.Api.NetworkResponse
import com.example.api.Api.Weathermodel

@Composable
fun WeatherHome(viewModel: WeatherViewModel)
{
    var city by remember{ mutableStateOf("") }
    var weatherResult = viewModel.result.observeAsState()
    Surface(modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)){
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp), horizontalAlignment = Alignment.CenterHorizontally){
            Text(
                text = "My Weather App",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 20.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                OutlinedTextField(
                    value = city,
                    label = { Text("Enter any city") },
                    onValueChange = {city = it},
                    singleLine = true
                )
//                Spacer(modifier = Modifier.width(10.dp))
                IconButton(
                    onClick = {viewModel.getData(city)}
                ){
                    Icon(Icons.Default.Search, "Search Icon")
                }
            }

            // AFTER API CALLING

            when(val result = weatherResult.value){
                is NetworkResponse.error->{
                    Text(result.message)
                }
                is NetworkResponse.success->{
                    ResultUiScreen(result.data)
                }
                NetworkResponse.Loading->{
                    CircularProgressIndicator()
                }
                null -> {}
            }
        }
    }
}


@Composable
fun ResultUiScreen(data: Weathermodel){
    Text("${data.location.name} ${data.location.country} ")
}