package com.proconnect3.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proconnect3.model.Booking;
import com.proconnect3.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repo;

    public List<Booking> getUserBookings(String email) {
        return repo.findByUserEmail(email);
    }
    public String saveBooking(Booking booking) {
        repo.save(booking);
        return "Booking Saved Successfully";
    }
}