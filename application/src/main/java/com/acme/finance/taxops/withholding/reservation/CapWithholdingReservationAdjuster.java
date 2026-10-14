package com.acme.finance.taxops.withholding.reservation;

public record CapWithholdingReservationAdjuster(double cap) implements WithholdingReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingReservation item, double value) {
        return Math.min(value, cap);
    }
}
