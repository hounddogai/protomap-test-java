package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record SeasonalPerformanceObligationSegmentStartsAtOffsetAdjuster(
        double weight) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
