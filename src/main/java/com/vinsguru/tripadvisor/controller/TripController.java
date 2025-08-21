package com.vinsguru.tripadvisor.controller;


import com.vinsguru.tripadvisor.dto.FlightReservationResponse;
import com.vinsguru.tripadvisor.dto.TripPlan;
import com.vinsguru.tripadvisor.dto.TripReservationRequest;
import com.vinsguru.tripadvisor.service.TripPlanService;
import com.vinsguru.tripadvisor.service.TripReservationService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("trip")
@RequiredArgsConstructor
public class TripController {

    private static final Logger logger = LoggerFactory.getLogger(TripController.class);

    private final TripPlanService tripPlanService;
    private final TripReservationService tripReservationService;

    @GetMapping("{airportCode}")
    public TripPlan getTripPlan(@PathVariable String airportCode){
        logger.info("airport code {}, is Virtual: {}",airportCode,Thread.currentThread().isVirtual());
        return this.tripPlanService.getTripPlan(airportCode);
    }

    @PostMapping("reserve")
    public FlightReservationResponse reserveFlight(@RequestBody TripReservationRequest request){
        return this.tripReservationService.reserve(request);
    }
}
