package com.acme.finance.investor.distribution.target;

import java.util.Map;

public record TitleDistributionManifestAdjuster(Map<String, Double> factors) implements DistributionManifestFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DistributionManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
