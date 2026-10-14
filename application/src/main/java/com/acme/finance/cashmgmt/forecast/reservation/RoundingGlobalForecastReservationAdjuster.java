package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalForecastReservationAdjuster(double step) implements GlobalForecastReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalForecastReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
