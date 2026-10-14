package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitSnapshotAdjuster(double step) implements SpendLimitSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
