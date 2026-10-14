package com.acme.finance.revrec.performanceobligation.segment;

public record PercentPerformanceObligationSegmentAdjuster(
        double percent) implements PerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
