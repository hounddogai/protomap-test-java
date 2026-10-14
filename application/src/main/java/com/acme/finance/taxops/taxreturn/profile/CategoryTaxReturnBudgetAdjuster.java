package com.acme.finance.taxops.taxreturn.profile;

import java.util.Map;

public record CategoryTaxReturnBudgetAdjuster(Map<String, Double> factors) implements TaxReturnBudgetAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(TaxReturnBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
