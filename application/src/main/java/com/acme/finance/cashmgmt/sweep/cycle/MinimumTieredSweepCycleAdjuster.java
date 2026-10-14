package com.acme.finance.cashmgmt.sweep.cycle;

public record MinimumTieredSweepCycleAdjuster(double minimum) implements TieredSweepCycleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredSweepCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
