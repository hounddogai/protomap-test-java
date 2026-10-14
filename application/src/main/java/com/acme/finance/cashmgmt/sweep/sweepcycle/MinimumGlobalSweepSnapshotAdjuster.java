package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record MinimumGlobalSweepSnapshotAdjuster(double minimum) implements GlobalSweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalSweepSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
