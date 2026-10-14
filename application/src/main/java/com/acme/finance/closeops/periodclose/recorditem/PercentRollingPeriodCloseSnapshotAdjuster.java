package com.acme.finance.closeops.periodclose.recorditem;

public record PercentRollingPeriodCloseSnapshotAdjuster(double percent) implements RollingPeriodCloseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingPeriodCloseSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
