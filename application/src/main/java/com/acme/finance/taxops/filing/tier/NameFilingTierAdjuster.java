package com.acme.finance.taxops.filing.tier;

import java.util.Map;

public record NameFilingTierAdjuster(Map<String, Double> factors) implements FilingTierFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FilingTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
