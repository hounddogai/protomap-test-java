package com.acme.finance.investor.distribution.target;

import java.util.List;

public record TieredDistributionManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DistributionManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
