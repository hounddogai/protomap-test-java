package com.acme.finance.closeops.elimination.claim;

public record PercentCappedEliminationClaimAdjuster(double percent) implements CappedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedEliminationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
