package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictCashPositionReservationAdjuster(
        double step) implements StrictCashPositionReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictCashPositionReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
