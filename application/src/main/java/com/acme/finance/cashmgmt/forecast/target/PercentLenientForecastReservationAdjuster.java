package com.acme.finance.cashmgmt.forecast.target;

public record PercentLenientForecastReservationAdjuster(double percent) implements LenientForecastReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientForecastReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
