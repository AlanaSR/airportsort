package org.example;

import org.example.model.Flight;
import org.example.service.FlightBuilder;
import org.example.service.FlightFilter;

import java.util.List;

public class Main {

    private final FlightBuilder flightBuilder;
    private final FlightFilter flightFilter;

    public Main(FlightBuilder flightBuilder, FlightFilter flightFilter) {
        this.flightBuilder = flightBuilder;
        this.flightFilter = flightFilter;
    }

    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();
        System.out.println(flights);
        System.out.println("-----------");
        System.out.println(FlightFilter.filterBeforeNow(flights));
        System.out.println("-----------");
        System.out.println(FlightFilter.filterSegmentsArrivalsEarlierDepart(flights));
        System.out.println("-----------");
        System.out.println(FlightFilter.filterGroundTimeMoreTwoHours(flights));
    }

}