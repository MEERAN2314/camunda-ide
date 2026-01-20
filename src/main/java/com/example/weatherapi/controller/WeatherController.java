package com.example.weatherapi.controller;

import com.example.weatherapi.model.WeatherResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final Random random = new Random();

    @GetMapping("/getWeather")
    public ResponseEntity<WeatherResponse> getWeather() {
        // Simulate weather check - randomly return Good or Bad
        String weather = random.nextBoolean() ? "Good" : "Bad";
        
        WeatherResponse response = new WeatherResponse(weather);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{city}")
    public ResponseEntity<WeatherResponse> getWeatherStatusByCity(@PathVariable String city) {
        // Simulate weather check for specific city
        String weather = random.nextBoolean() ? "Good" : "Bad";
        
        WeatherResponse response = new WeatherResponse(weather, city);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/check")
    public ResponseEntity<WeatherResponse> checkWeather(@RequestBody WeatherRequest request) {
        // For POST requests with request body
        String weather = random.nextBoolean() ? "Good" : "Bad";
        
        WeatherResponse response = new WeatherResponse(weather, request.getCity());
        return ResponseEntity.ok(response);
    }

    // Simple request class for POST endpoint
    public static class WeatherRequest {
        private String city;

        public WeatherRequest() {}

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }
    }
}