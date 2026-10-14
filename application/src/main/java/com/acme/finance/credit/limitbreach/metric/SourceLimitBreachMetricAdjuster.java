package com.acme.finance.credit.limitbreach.metric;

import java.util.Map;

public record SourceLimitBreachMetricAdjuster(Map<String, Double> factors) implements LimitBreachMetricModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LimitBreachMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
