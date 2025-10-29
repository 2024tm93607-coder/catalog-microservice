package com.example.demo_mtech.repository;

import com.example.demo_mtech.model.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {
}