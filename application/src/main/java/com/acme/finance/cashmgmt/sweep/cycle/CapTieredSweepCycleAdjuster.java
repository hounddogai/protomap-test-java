package com.acme.finance.cashmgmt.sweep.cycle;

public record CapTieredSweepCycleAdjuster(double cap) implements TieredSweepCycleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredSweepCycle item, double value) {
        return Math.min(value, cap);
    }
}
