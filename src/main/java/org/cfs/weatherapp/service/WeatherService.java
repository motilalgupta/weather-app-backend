package org.cfs.weatherapp.service;

import org.cfs.weatherapp.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;
    @Value("${weather.api.url}")
    private String apiUrl;
    @Value("${weather.api.forecast.url}")
    private String apiForeCastUrl;

    WeatherResponse weatherResponse = new WeatherResponse();

    private RestTemplate template = new RestTemplate();

    public String test(){
        return "Good";
    }

    public WeatherResponse getData(String city){
        String url = apiUrl+"?key="+apiKey+"&q="+city;
        Root response = template.getForObject(url, Root.class);

        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setCondition(response.getCurrent().getCondition().text);
        weatherResponse.setTemperature(response.getCurrent().temp_c);

        return weatherResponse;
    }
    public WeatherForcastResponse getForCast(String city, int days){
        WeatherForcastResponse weatherForcastResponse = new WeatherForcastResponse();
        WeatherResponse weatherResponse = getData(city);
        weatherForcastResponse.setWeatherResponse(weatherResponse);

        String url = apiForeCastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse = template.getForObject(url,Root.class);

        System.out.println("Current URL: " + url);

        List<DayTemp> dayList = new ArrayList<>();

        Forecast forecast = apiResponse.getForecast();

        ArrayList<Forecastday> forecastday = forecast.getForecastday();
        for(Forecastday rs: forecastday){
            DayTemp d = new DayTemp();
            d.setDate(rs.getDate());
            d.setMaxTemp(rs.getDay().maxtemp_c);
            d.setMinTemp(rs.getDay().getMintemp_c());
            d.setAvgTemp(rs.getDay().avgtemp_c);

            dayList.add(d);
        }
        weatherForcastResponse.setDayTemp(dayList);
        return weatherForcastResponse;
    }
}
