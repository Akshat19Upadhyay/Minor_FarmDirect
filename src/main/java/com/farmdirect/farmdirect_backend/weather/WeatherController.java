package com.farmdirect.farmdirect_backend.weather;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@CrossOrigin(origins = "*")
public class WeatherController {

    @GetMapping
    public WeatherResponse getWeather(@RequestParam String city) {

        return new WeatherResponse(
                city,
                "Sunny",
                29.5,
                60
        );
    }
}
