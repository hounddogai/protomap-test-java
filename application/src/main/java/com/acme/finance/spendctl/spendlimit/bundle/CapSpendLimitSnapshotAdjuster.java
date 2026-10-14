package com.acme.finance.spendctl.spendlimit.bundle;

public record CapSpendLimitSnapshotAdjuster(double cap) implements SpendLimitSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
