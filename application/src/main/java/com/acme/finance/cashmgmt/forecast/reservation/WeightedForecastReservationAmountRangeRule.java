package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedForecastReservationAmountRangeRule(
        double min,
        double max) implements WeightedForecastReservationRule {
    @Override
    public List<String> check(WeightedForecastReservation item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
