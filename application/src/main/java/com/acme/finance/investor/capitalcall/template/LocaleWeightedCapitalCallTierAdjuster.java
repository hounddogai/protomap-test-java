package com.acme.finance.investor.capitalcall.template;

import java.util.Map;

public record LocaleWeightedCapitalCallTierAdjuster(
        Map<String, Double> factors) implements WeightedCapitalCallTierModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(WeightedCapitalCallTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
