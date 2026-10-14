package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;

public record TieredDistributionSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DistributionSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
