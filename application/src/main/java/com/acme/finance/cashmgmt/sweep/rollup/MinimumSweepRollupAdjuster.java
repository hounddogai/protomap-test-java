package com.acme.finance.cashmgmt.sweep.rollup;

public record MinimumSweepRollupAdjuster(double minimum) implements SweepRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
