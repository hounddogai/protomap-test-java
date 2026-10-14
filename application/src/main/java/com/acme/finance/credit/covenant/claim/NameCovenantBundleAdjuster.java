package com.acme.finance.credit.covenant.claim;

import java.util.Map;

public record NameCovenantBundleAdjuster(Map<String, Double> factors) implements CovenantBundleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
