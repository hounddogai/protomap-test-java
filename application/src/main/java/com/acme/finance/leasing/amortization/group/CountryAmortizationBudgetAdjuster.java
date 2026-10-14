package com.acme.finance.leasing.amortization.group;

import java.util.Map;

public record CountryAmortizationBudgetAdjuster(Map<String, Double> factors) implements AmortizationBudgetAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AmortizationBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
