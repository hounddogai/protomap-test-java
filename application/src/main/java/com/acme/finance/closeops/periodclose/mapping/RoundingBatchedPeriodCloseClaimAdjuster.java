package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPeriodCloseClaimAdjuster(double step) implements BatchedPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPeriodCloseClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
