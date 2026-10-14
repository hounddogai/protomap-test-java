package com.acme.finance.cashmgmt.forecast.forecastreservation;

public record RegionalForecastReservationFxRateOffsetAdjuster(
        double weight) implements RegionalForecastReservationStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RegionalForecastReservation item, double value) {
        return value + item.getFxRate() * weight;
    }
}
