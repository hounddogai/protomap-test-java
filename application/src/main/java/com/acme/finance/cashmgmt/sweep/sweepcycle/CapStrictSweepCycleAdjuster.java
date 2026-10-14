package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record CapStrictSweepCycleAdjuster(double cap) implements StrictSweepCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictSweepCycle item, double value) {
        return Math.min(value, cap);
    }
}
