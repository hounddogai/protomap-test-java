package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientForecastReservationAdjuster(double step) implements LenientForecastReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientForecastReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
