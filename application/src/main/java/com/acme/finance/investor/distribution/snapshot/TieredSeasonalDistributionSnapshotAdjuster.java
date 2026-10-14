package com.acme.finance.investor.distribution.snapshot;

import java.util.List;

public record TieredSeasonalDistributionSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
