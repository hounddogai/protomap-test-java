package com.acme.finance.credit.covenant.allocation;

import java.util.Map;

public record NameCovenantPolicyAdjuster(Map<String, Double> factors) implements CovenantPolicyFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
