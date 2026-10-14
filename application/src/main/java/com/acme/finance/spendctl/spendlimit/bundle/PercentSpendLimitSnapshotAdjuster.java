package com.acme.finance.spendctl.spendlimit.bundle;

public record PercentSpendLimitSnapshotAdjuster(double percent) implements SpendLimitSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
