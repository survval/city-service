package com.example.cityservice.service;

import com.example.cityservice.model.City;

import java.util.List;

public interface CityService {
    List<City> getAllCities();
    City getCityById(Long id);
    City saveCity(City city);
    void deleteCity(Long id);
}