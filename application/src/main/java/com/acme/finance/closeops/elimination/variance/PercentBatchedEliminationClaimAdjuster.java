package com.acme.finance.closeops.elimination.variance;

public record PercentBatchedEliminationClaimAdjuster(double percent) implements BatchedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedEliminationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
