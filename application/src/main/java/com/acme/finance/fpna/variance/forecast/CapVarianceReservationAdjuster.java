package com.acme.finance.fpna.variance.forecast;

public record CapVarianceReservationAdjuster(double cap) implements VarianceReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(VarianceReservation item, double value) {
        return Math.min(value, cap);
    }
}
