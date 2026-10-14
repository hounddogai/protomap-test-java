package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.Map;

public record UnitRenewalBudgetAdjuster(Map<String, Double> factors) implements RenewalBudgetFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RenewalBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
