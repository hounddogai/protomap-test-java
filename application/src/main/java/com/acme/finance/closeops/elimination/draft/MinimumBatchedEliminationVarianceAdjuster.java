package com.acme.finance.closeops.elimination.draft;

public record MinimumBatchedEliminationVarianceAdjuster(double minimum) implements BatchedEliminationVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedEliminationVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
