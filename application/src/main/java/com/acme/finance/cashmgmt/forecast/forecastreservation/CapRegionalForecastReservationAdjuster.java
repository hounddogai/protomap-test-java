package com.acme.finance.cashmgmt.forecast.forecastreservation;

public record CapRegionalForecastReservationAdjuster(double cap) implements RegionalForecastReservationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalForecastReservation item, double value) {
        return Math.min(value, cap);
    }
}
