package com.acme.finance.regreport.statutoryreturn.assignment;

public record PercentStatutoryReturnReservationAdjuster(double percent) implements StatutoryReturnReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
