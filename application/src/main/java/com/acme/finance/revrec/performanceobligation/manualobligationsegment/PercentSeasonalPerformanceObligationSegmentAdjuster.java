package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record PercentSeasonalPerformanceObligationSegmentAdjuster(
        double percent) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
