package com.acme.finance.revrec.performanceobligation.milestone;

public record MinimumPerformanceObligationSnapshotAdjuster(
        double minimum) implements PerformanceObligationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
