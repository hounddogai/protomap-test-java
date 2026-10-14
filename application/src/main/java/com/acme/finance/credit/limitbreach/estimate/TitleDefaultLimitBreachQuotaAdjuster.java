package com.acme.finance.credit.limitbreach.estimate;

import java.util.Map;

public record TitleDefaultLimitBreachQuotaAdjuster(
        Map<String, Double> factors) implements DefaultLimitBreachQuotaModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DefaultLimitBreachQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
