package com.acme.finance.credit.limitbreach.metric;

import java.util.Map;

public record NameLimitBreachEntryAdjuster(Map<String, Double> factors) implements LimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LimitBreachEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
