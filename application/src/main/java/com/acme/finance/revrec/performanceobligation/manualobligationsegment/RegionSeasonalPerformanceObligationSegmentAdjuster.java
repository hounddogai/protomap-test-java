package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.Map;

public record RegionSeasonalPerformanceObligationSegmentAdjuster(
        Map<String, Double> factors) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
