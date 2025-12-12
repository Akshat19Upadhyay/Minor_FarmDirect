package com.farmdirect.farmdirect_backend.weather;

public class WeatherResponse {
    public String city;
    public String condition;
    public double temperature;
    public int humidity;

    public WeatherResponse(String city, String condition, double temperature, int humidity) {
        this.city = city;
        this.condition = condition;
        this.temperature = temperature;
        this.humidity = humidity;
    }
}
