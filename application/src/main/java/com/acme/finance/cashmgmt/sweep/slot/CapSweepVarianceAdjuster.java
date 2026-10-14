package com.acme.finance.cashmgmt.sweep.slot;

public record CapSweepVarianceAdjuster(double cap) implements SweepVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepVariance item, double value) {
        return Math.min(value, cap);
    }
}
