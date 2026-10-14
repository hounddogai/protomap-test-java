package com.acme.finance.credit.limitbreach.baseline;

import java.util.Map;

public record NameLimitBreachBaselineAdjuster(Map<String, Double> factors) implements LimitBreachBaselineFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LimitBreachBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
