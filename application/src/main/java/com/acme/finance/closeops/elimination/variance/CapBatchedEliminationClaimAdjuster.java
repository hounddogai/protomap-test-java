package com.acme.finance.closeops.elimination.variance;

public record CapBatchedEliminationClaimAdjuster(double cap) implements BatchedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedEliminationClaim item, double value) {
        return Math.min(value, cap);
    }
}
