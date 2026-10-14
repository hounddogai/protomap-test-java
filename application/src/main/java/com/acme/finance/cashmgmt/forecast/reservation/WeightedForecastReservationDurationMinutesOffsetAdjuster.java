package com.acme.finance.cashmgmt.forecast.reservation;

public record WeightedForecastReservationDurationMinutesOffsetAdjuster(
        double weight) implements WeightedForecastReservationFactor {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(WeightedForecastReservation item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
