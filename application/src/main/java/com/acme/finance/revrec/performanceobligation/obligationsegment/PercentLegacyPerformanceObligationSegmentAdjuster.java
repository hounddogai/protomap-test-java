package com.acme.finance.revrec.performanceobligation.obligationsegment;

public record PercentLegacyPerformanceObligationSegmentAdjuster(
        double percent) implements LegacyPerformanceObligationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPerformanceObligationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
