package com.acme.finance.cashmgmt.forecast.reservation;

public record MinimumWeightedForecastReservationAdjuster(double minimum) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
