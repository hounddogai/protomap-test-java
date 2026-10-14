package com.acme.finance.closeops.periodclose.recorditem;

public record CapRollingPeriodCloseSnapshotAdjuster(double cap) implements RollingPeriodCloseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPeriodCloseSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
