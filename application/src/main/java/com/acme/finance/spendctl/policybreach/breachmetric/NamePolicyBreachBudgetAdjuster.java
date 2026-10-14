package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.Map;

public record NamePolicyBreachBudgetAdjuster(Map<String, Double> factors) implements PolicyBreachBudgetFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PolicyBreachBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
