package com.acme.finance.spendctl.policybreach.mapping;

import java.util.Map;

public record TitlePolicyBreachMappingAdjuster(Map<String, Double> factors) implements PolicyBreachMappingFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PolicyBreachMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
