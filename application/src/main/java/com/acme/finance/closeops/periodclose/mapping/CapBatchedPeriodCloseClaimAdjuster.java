package com.acme.finance.closeops.periodclose.mapping;

public record CapBatchedPeriodCloseClaimAdjuster(double cap) implements BatchedPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPeriodCloseClaim item, double value) {
        return Math.min(value, cap);
    }
}
