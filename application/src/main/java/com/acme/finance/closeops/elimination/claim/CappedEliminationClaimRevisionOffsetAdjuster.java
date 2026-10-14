package com.acme.finance.closeops.elimination.claim;

public record CappedEliminationClaimRevisionOffsetAdjuster(double weight) implements CappedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(CappedEliminationClaim item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
