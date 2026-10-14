package com.acme.finance.investor.distribution.assignment;

import java.util.Map;

public record CategoryDistributionTemplateAdjuster(
        Map<String, Double> factors) implements DistributionTemplateModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(DistributionTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
