package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record MinimumSeasonalPerformanceObligationSegmentAdjuster(
        double minimum) implements SeasonalPerformanceObligationSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPerformanceObligationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
