package com.acme.finance.investor.distribution.distributionmanifest;

public record PercentDistributionSnapshotAdjuster(double percent) implements DistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
