package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingPeriodCloseSnapshotAdjuster(double step) implements RollingPeriodCloseSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingPeriodCloseSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
