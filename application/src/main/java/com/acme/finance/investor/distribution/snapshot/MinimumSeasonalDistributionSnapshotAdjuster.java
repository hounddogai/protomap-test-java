package com.acme.finance.investor.distribution.snapshot;

public record MinimumSeasonalDistributionSnapshotAdjuster(
        double minimum) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
