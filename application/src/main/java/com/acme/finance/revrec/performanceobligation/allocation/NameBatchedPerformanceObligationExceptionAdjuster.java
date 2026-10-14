package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.Map;

public record NameBatchedPerformanceObligationExceptionAdjuster(
        Map<String, Double> factors) implements BatchedPerformanceObligationExceptionAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedPerformanceObligationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
