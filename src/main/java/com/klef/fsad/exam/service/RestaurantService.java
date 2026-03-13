package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    
    @Autowired
    private RestaurantRepository restaurantRepository;
    
    // Add Restaurant
    public Restaurant addRestaurant(Restaurant restaurant) {
        if (restaurant.getRestaurantId() == null) {
            throw new RuntimeException("Restaurant ID must not be null");
        }
        return restaurantRepository.save(restaurant);
    }
    
    // Get All Restaurants
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
    
    // Get Restaurant by ID
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with ID: " + id));
    }
}
