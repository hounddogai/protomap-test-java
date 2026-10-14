package com.acme.finance.closeops.elimination.draft;

public record CapBatchedEliminationVarianceAdjuster(double cap) implements BatchedEliminationVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedEliminationVariance item, double value) {
        return Math.min(value, cap);
    }
}
