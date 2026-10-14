package com.acme.finance.cashmgmt.forecast.reservation;

public record GlobalForecastReservationLimitOffsetAdjuster(double weight) implements GlobalForecastReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(GlobalForecastReservation item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
