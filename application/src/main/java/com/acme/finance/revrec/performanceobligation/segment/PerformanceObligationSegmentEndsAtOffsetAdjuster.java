package com.acme.finance.revrec.performanceobligation.segment;

public record PerformanceObligationSegmentEndsAtOffsetAdjuster(
        double weight) implements PerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationSegment item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
