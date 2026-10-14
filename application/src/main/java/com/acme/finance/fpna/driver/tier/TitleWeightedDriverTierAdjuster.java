package com.acme.finance.fpna.driver.tier;

import java.util.Map;

public record TitleWeightedDriverTierAdjuster(Map<String, Double> factors) implements WeightedDriverTierFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedDriverTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
