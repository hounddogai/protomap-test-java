package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public record CapSweepReservationAdjuster(double cap) implements SweepReservationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepReservation item, double value) {
        return Math.min(value, cap);
    }
}
