package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepReservationAdjuster(double step) implements SweepReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
