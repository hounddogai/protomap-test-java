package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

public record TieredWeightedNexusDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedNexusDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedNexusDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
