package com.acme.finance.investor.distribution.snapshot;

public record SeasonalDistributionSnapshotAttemptsOffsetAdjuster(
        double weight) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
