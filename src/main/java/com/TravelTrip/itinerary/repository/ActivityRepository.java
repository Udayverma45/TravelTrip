package com.TravelTrip.itinerary.repository;

import com.TravelTrip.itinerary.entity.Activity;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByItineraryIdOrderByDisplayOrdweAsc(Long itineraryId);
    List<Activity> findByItineraryTripOrderByDisplayOrderAsc(Long tripId);

}
