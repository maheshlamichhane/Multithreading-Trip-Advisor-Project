package com.vinsguru.tripadvisor.service;

import com.vinsguru.tripadvisor.client.FlightReservationServiceClient;
import com.vinsguru.tripadvisor.client.FlightSearchServiceClient;
import com.vinsguru.tripadvisor.dto.Flight;
import com.vinsguru.tripadvisor.dto.FlightReservationRequest;
import com.vinsguru.tripadvisor.dto.FlightReservationResponse;
import com.vinsguru.tripadvisor.dto.TripReservationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@RequiredArgsConstructor
@Service
public class TripReservationService {

    private final FlightSearchServiceClient searchServiceClient;
    private final FlightReservationServiceClient flightReservationServiceClient;

    public FlightReservationResponse reserve(TripReservationRequest tripReservationRequest){
        var flights = this.searchServiceClient.getFlights(tripReservationRequest.departure(),tripReservationRequest.arrival());
        var bestDeal = flights.stream().min(Comparator.comparingInt(Flight::price));
        var flight = bestDeal.orElseThrow(() -> new IllegalStateException("no flight found"));
        var reservationRequest = new FlightReservationRequest(tripReservationRequest.departure(),tripReservationRequest.arrival(),flight.flightNumber(),tripReservationRequest.date());
        return this.flightReservationServiceClient.reserve(reservationRequest);
    }
}
