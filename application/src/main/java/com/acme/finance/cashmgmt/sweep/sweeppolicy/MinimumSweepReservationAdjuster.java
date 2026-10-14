package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record MinimumSweepReservationAdjuster(double minimum) implements SweepReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
