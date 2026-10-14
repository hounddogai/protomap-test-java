package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.List;

public record TieredWeightedForecastReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
