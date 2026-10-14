package com.acme.finance.cashmgmt.sweep.overrideitem;

public record MinimumSweepOverrideAdjuster(double minimum) implements SweepOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
