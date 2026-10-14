package com.acme.finance.revrec.performanceobligation.segment;

import java.util.Map;

public record LabelPerformanceObligationSegmentAdjuster(
        Map<String, Double> factors) implements PerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PerformanceObligationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
