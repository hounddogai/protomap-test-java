package com.acme.finance.closeops.elimination.policy;

import java.util.Map;

public record NameEliminationPolicyAdjuster(Map<String, Double> factors) implements EliminationPolicyAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(EliminationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
