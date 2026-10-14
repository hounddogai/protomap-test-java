package com.acme.finance.credit.covenant.plan;

import java.util.Map;

public record LocaleStrictCovenantPlanAdjuster(Map<String, Double> factors) implements StrictCovenantPlanModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(StrictCovenantPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
