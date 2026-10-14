package com.acme.finance.cashmgmt.cashposition.reservation;

public record CapStrictCashPositionReservationAdjuster(double cap) implements StrictCashPositionReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictCashPositionReservation item, double value) {
        return Math.min(value, cap);
    }
}
