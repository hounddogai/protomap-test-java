package com.acme.finance.investor.distribution.mapping;

import java.util.Map;

public record TitleDistributionMappingAdjuster(Map<String, Double> factors) implements DistributionMappingModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DistributionMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
