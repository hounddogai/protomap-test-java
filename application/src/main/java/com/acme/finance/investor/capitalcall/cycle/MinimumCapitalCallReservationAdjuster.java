package com.acme.finance.investor.capitalcall.cycle;

public record MinimumCapitalCallReservationAdjuster(double minimum) implements CapitalCallReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
