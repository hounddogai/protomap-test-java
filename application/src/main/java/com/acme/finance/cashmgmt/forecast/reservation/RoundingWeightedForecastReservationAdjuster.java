package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedForecastReservationAdjuster(double step) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
