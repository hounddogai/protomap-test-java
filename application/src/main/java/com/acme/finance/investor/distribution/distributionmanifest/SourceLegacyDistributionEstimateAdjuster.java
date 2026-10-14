package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.Map;

public record SourceLegacyDistributionEstimateAdjuster(
        Map<String, Double> factors) implements LegacyDistributionEstimateAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LegacyDistributionEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
