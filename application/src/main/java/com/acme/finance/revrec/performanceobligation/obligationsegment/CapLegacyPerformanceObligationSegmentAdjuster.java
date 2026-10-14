package com.acme.finance.revrec.performanceobligation.obligationsegment;

public record CapLegacyPerformanceObligationSegmentAdjuster(
        double cap) implements LegacyPerformanceObligationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPerformanceObligationSegment item, double value) {
        return Math.min(value, cap);
    }
}
