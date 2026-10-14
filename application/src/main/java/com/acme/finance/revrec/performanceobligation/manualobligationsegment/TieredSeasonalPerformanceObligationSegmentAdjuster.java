package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;

public record TieredSeasonalPerformanceObligationSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
