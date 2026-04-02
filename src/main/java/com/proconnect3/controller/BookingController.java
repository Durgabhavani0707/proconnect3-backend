package com.proconnect3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.proconnect3.model.Booking;
import com.proconnect3.service.BookingService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService service;

    @GetMapping("/{email}")
    public List<Booking> getBookings(@PathVariable String email) {
        return service.getUserBookings(email);
    }
    @PostMapping("/add")
    public String addBooking(@RequestBody Booking booking) {
        return service.saveBooking(booking);
    }
}