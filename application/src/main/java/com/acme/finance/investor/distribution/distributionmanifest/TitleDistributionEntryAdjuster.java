package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.Map;

public record TitleDistributionEntryAdjuster(Map<String, Double> factors) implements DistributionEntryModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DistributionEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
