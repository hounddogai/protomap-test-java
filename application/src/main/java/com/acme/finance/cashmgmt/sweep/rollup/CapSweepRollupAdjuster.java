package com.acme.finance.cashmgmt.sweep.rollup;

public record CapSweepRollupAdjuster(double cap) implements SweepRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepRollup item, double value) {
        return Math.min(value, cap);
    }
}
