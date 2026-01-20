package com.example.weatherapi.model;

public class WeatherResponse {
    private String weather;
    private String city;
    private long timestamp;

    public WeatherResponse() {
        this.timestamp = System.currentTimeMillis();
    }

    public WeatherResponse(String weather) {
        this();
        this.weather = weather;
        this.city = "Unknown";
    }

    public WeatherResponse(String weather, String city) {
        this();
        this.weather = weather;
        this.city = city;
    }

    // Getters and Setters
    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}