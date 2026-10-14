package com.acme.finance.cashmgmt.forecast.reservation;

public record CapGlobalForecastReservationAdjuster(double cap) implements GlobalForecastReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalForecastReservation item, double value) {
        return Math.min(value, cap);
    }
}
