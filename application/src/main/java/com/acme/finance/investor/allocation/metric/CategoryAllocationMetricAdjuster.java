package com.acme.finance.investor.allocation.metric;

import java.util.Map;

public record CategoryAllocationMetricAdjuster(Map<String, Double> factors) implements AllocationMetricModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AllocationMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
