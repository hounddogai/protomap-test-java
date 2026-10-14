package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyPerformanceObligationSegmentAdjuster(
        double step) implements LegacyPerformanceObligationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyPerformanceObligationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
