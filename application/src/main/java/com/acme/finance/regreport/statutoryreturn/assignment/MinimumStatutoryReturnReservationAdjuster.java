package com.acme.finance.regreport.statutoryreturn.assignment;

public record MinimumStatutoryReturnReservationAdjuster(double minimum) implements StatutoryReturnReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
