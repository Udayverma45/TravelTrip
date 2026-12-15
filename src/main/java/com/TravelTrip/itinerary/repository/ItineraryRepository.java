package com.TravelTrip.itinerary.repository;

import com.TravelTrip.itinerary.entity.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ItineraryRepository extends JpaRepository<Itinerary,Long> {

    List<Itinerary> findByTripOrderByItineraryDateAsc(Long tripId);
    Optional<Itinerary> findByTripAndItineraryDate(Long tripId, LocalDate itineraryDate);
    boolean existsByTripIdAndItineraryDate(Long tripId, LocalDate itineraryDate);
}
