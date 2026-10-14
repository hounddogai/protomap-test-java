package com.acme.finance.cashmgmt.sweep.target;

public record MinimumGlobalSweepBundleAdjuster(double minimum) implements GlobalSweepBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalSweepBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
