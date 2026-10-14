package com.acme.finance.closeops.elimination.variance;

public record MinimumBatchedEliminationClaimAdjuster(double minimum) implements BatchedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedEliminationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
