package com.acme.finance.credit.limitbreach.metric;

import java.util.Map;

public record TitleManualLimitBreachGroupAdjuster(Map<String, Double> factors) implements ManualLimitBreachGroupStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualLimitBreachGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
