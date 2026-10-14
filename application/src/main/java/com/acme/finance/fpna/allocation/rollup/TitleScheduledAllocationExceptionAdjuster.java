package com.acme.finance.fpna.allocation.rollup;

import java.util.Map;

public record TitleScheduledAllocationExceptionAdjuster(
        Map<String, Double> factors) implements ScheduledAllocationExceptionModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledAllocationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
