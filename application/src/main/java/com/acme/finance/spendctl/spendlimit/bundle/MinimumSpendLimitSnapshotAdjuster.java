package com.acme.finance.spendctl.spendlimit.bundle;

public record MinimumSpendLimitSnapshotAdjuster(double minimum) implements SpendLimitSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
