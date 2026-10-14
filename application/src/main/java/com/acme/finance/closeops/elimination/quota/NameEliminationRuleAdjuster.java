package com.acme.finance.closeops.elimination.quota;

import java.util.Map;

public record NameEliminationRuleAdjuster(Map<String, Double> factors) implements EliminationRuleStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(EliminationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
