package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public record CapTieredPerformanceObligationSegmentAdjuster(
        double cap) implements TieredPerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPerformanceObligationSegment item, double value) {
        return Math.min(value, cap);
    }
}
