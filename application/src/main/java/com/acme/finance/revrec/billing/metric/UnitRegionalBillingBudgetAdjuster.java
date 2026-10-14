package com.acme.finance.revrec.billing.metric;

import java.util.Map;

public record UnitRegionalBillingBudgetAdjuster(Map<String, Double> factors) implements RegionalBillingBudgetStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RegionalBillingBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
