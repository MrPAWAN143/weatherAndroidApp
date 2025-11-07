package com.example.api

import android.app.admin.NetworkEvent
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api.Api.Constants
import com.example.api.Api.NetworkResponse
import com.example.api.Api.RetrofitInstance
import com.example.api.Api.WeatherApi
import com.example.api.Api.Weathermodel
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel(){
    private val weatherApi = RetrofitInstance.weatherApi
    private val _result = MutableLiveData<NetworkResponse<Weathermodel>>()

    val result: LiveData<NetworkResponse<Weathermodel>> = _result


    fun getData(city: String){
        _result.value = NetworkResponse.Loading
        viewModelScope.launch {
            try {
                val response = weatherApi.getWeather(Constants.apikey, city)
                if(response.isSuccessful){
                    response.body()?.let{
                        _result.value = NetworkResponse.success(it)
                    }
                }else{
                    _result.value = NetworkResponse.error("Failed to load data")
                }
            }catch (e : Exception){
                _result.value = NetworkResponse.error("Failed to load data due to ${e.toString()}")
            }
        }
    }
}
