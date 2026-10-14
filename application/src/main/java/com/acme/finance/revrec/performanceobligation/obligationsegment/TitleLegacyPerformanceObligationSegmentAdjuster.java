package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.Map;

public record TitleLegacyPerformanceObligationSegmentAdjuster(
        Map<String, Double> factors) implements LegacyPerformanceObligationSegmentAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyPerformanceObligationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
