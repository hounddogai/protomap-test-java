package com.acme.finance.regreport.statutoryreturn.assignment;

public record CapStatutoryReturnReservationAdjuster(double cap) implements StatutoryReturnReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnReservation item, double value) {
        return Math.min(value, cap);
    }
}
