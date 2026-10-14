package com.acme.finance.revrec.performanceobligation.metric;

public record MinimumBatchedPerformanceObligationCycleAdjuster(
        double minimum) implements BatchedPerformanceObligationCycleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPerformanceObligationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
