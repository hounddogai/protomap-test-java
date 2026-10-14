package com.acme.finance.investor.commitment.threshold;

public record DefaultCommitmentThresholdRevisionOffsetAdjuster(
        double weight) implements DefaultCommitmentThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(DefaultCommitmentThreshold item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
