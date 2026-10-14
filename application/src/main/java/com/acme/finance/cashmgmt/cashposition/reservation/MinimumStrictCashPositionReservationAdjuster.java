package com.acme.finance.cashmgmt.cashposition.reservation;

public record MinimumStrictCashPositionReservationAdjuster(
        double minimum) implements StrictCashPositionReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictCashPositionReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
