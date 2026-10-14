package com.acme.finance.cashmgmt.forecast.target;

public record LenientForecastReservationValueDateOffsetAdjuster(
        double weight) implements LenientForecastReservationModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(LenientForecastReservation item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
