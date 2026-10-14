package com.acme.finance.credit.covenant.rollup;

import java.util.Map;

public record NameCovenantPlanAdjuster(Map<String, Double> factors) implements CovenantPlanAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
