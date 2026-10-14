package com.acme.finance.investor.distribution.snapshot;

public record PercentSeasonalDistributionSnapshotAdjuster(
        double percent) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
