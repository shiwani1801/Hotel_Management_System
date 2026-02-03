package com.example.hotel.services;

import com.example.hotel.entity.Hotel;
import com.example.hotel.exception.ResourceNotFoundException;
import com.example.hotel.rapository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService{

    @Autowired
   private HotelRepository repository;

    @Override
    public Hotel create(Hotel hotel) {
        String hotelId = UUID.randomUUID().toString();
       hotel.setId(hotelId);
        return repository.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return repository.findAll();
    }

    @Override
    public Hotel get(String id) {
        return repository.findById(id).orElseThrow(()->new ResourceNotFoundException(" hotel with given id not found !!"));
    }
}
