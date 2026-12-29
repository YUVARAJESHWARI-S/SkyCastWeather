package com.pycompany.skycastweather

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.pycompany.skycastweather.data.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var cityInput: EditText
    private lateinit var searchButton: Button
    private lateinit var cityName: TextView
    private lateinit var temperature: TextView
    private lateinit var weatherDescription: TextView
    private lateinit var feelsLike: TextView
    private lateinit var humidity: TextView
    private lateinit var windSpeed: TextView

    private val apiKey = "739e5a7b11c26e9917c73257b4eabcde"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cityInput = findViewById(R.id.cityInput)
        searchButton = findViewById(R.id.searchButton)
        cityName = findViewById(R.id.cityName)
        temperature = findViewById(R.id.temperature)
        weatherDescription = findViewById(R.id.weatherDescription)
        feelsLike = findViewById(R.id.feelsLike)
        humidity = findViewById(R.id.humidity)
        windSpeed = findViewById(R.id.windSpeed)

        searchButton.setOnClickListener {
            val city = cityInput.text.toString().trim()

            if (city.isNotEmpty()) {
                getWeather(city)
            } else {
                cityInput.error = "Enter city name"
            }
        }
    }

    private fun getWeather(city: String) {
        lifecycleScope.launch {
            try {
                val response = withContext(Dispatchers.IO) {
                    RetrofitClient.weatherApi.getWeather(city, apiKey)
                }

                if (response.isSuccessful) {
                    val data = response.body()

                    if (data != null) {
                        cityName.text = data.name
                        temperature.text = "${data.main.temp.toInt()}°C"
                        weatherDescription.text =
                            data.weather.firstOrNull()?.description ?: "Unknown"
                        feelsLike.text = "Feels like: ${data.main.feels_like.toInt()}°C"
                        humidity.text = "Humidity: ${data.main.humidity}%"
                        windSpeed.text = "Wind: ${data.wind.speed} m/s"
                    }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "City not found or API error",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Network error. Check internet connection.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}