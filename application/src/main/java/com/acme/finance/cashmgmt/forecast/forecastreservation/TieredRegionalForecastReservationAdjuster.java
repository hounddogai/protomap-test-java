package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.List;

public record TieredRegionalForecastReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalForecastReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalForecastReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
