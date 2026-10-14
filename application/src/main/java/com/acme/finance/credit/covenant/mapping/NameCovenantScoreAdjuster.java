package com.acme.finance.credit.covenant.mapping;

import java.util.Map;

public record NameCovenantScoreAdjuster(Map<String, Double> factors) implements CovenantScoreModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
