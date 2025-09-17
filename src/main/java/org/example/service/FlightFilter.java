package org.example.service;

import org.example.model.Flight;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightFilter {

    public static List<Flight> filterBeforeNow(List<Flight> flight) {
        List<Flight> result = new ArrayList<>();
        for (int i = 0; i < flight.size(); i++) {
            if (LocalDateTime.now().isBefore(flight.get(i).getSegments().get(0).getDepartureDate())) {
                result.add(flight.get(i));
            }
        }
        return result;
    }

    public static List<Flight> filterSegmentsArrivalsEarlierDepart(List<Flight> flight) {
        List<Flight> result = new ArrayList<>();
        for (int i = 0; i < flight.size(); i++) {
            for (int j = 0; j < flight.get(i).getSegments().size(); j++) {

                if (flight.get(i).getSegments().get(j).getArrivalDate()
                        .isAfter(flight.get(i).getSegments().get(j).getDepartureDate())){
                    result.add(flight.get(i));
                }
            }
        }
        return result.stream().distinct().collect(Collectors.toList());
    }

    public static List<Flight> filterGroundTimeMoreTwoHours(List<Flight> flight) {
        List<Flight> result = new ArrayList<>();

        for (int i = 0; i < flight.size(); i++) {
            for (int j = 0; j < flight.get(i).getSegments().size()-1; j++) {
               LocalDateTime from = flight.get(i).getSegments().get(j).getArrivalDate();
               LocalDateTime to = flight.get(i).getSegments().get(j+1).getDepartureDate();

                Duration duration = Duration.between(from, to);

                if (duration.toHoursPart()<2){
                    result.add(flight.get(i));
                }
            }
        }
        return result;
    }
}
