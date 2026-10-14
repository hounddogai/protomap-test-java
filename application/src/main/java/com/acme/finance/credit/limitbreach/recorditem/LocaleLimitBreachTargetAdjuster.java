package com.acme.finance.credit.limitbreach.recorditem;

import java.util.Map;

public record LocaleLimitBreachTargetAdjuster(Map<String, Double> factors) implements LimitBreachTargetFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(LimitBreachTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
