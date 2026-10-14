package com.acme.finance.cashmgmt.sweep.profile;

public record CapSweepProfileAdjuster(double cap) implements SweepProfileAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepProfile item, double value) {
        return Math.min(value, cap);
    }
}
