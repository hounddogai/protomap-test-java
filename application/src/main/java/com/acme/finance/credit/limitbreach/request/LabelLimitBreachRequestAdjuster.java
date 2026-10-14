package com.acme.finance.credit.limitbreach.request;

import java.util.Map;

public record LabelLimitBreachRequestAdjuster(Map<String, Double> factors) implements LimitBreachRequestFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LimitBreachRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
