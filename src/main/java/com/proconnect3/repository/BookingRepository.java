package com.proconnect3.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.proconnect3.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByUserEmail(String userEmail);
}