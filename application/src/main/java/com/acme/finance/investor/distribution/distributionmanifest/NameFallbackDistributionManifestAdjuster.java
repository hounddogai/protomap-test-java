package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.Map;

public record NameFallbackDistributionManifestAdjuster(
        Map<String, Double> factors) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
