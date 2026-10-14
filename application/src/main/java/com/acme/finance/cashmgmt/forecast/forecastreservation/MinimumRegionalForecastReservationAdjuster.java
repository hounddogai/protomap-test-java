package com.acme.finance.cashmgmt.forecast.forecastreservation;

public record MinimumRegionalForecastReservationAdjuster(double minimum) implements RegionalForecastReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalForecastReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
