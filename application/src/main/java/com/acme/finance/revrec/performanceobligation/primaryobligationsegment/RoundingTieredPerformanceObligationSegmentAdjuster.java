package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPerformanceObligationSegmentAdjuster(
        double step) implements TieredPerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPerformanceObligationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
