package com.acme.finance.revrec.performanceobligation.segment;

public record MinimumPerformanceObligationSegmentAdjuster(
        double minimum) implements PerformanceObligationSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
