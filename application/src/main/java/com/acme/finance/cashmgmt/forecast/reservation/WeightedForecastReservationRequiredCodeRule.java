package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastReservationRequiredCodeRule(String message) implements WeightedForecastReservationRule {
    @Override
    public List<String> check(WeightedForecastReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
