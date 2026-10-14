package com.acme.finance.cashmgmt.forecast.forecastreservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalForecastReservationAdjuster(double step) implements RegionalForecastReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalForecastReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
