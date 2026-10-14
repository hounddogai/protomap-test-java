package com.acme.finance.fpna.planversion.allocation;

import java.util.Map;

public record CountryWeightedPlanVersionTierAdjuster(
        Map<String, Double> factors) implements WeightedPlanVersionTierModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedPlanVersionTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
