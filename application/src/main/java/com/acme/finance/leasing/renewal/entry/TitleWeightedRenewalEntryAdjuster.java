package com.acme.finance.leasing.renewal.entry;

import java.util.Map;

public record TitleWeightedRenewalEntryAdjuster(Map<String, Double> factors) implements WeightedRenewalEntryFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedRenewalEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
