package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalPerformanceObligationSegmentAdjuster(
        double step) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
