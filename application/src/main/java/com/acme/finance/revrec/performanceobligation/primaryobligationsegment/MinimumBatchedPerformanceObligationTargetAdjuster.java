package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public record MinimumBatchedPerformanceObligationTargetAdjuster(
        double minimum) implements BatchedPerformanceObligationTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPerformanceObligationTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
