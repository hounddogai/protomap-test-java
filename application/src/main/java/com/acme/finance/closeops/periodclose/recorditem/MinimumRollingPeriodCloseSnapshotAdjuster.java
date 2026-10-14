package com.acme.finance.closeops.periodclose.recorditem;

public record MinimumRollingPeriodCloseSnapshotAdjuster(double minimum) implements RollingPeriodCloseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingPeriodCloseSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
