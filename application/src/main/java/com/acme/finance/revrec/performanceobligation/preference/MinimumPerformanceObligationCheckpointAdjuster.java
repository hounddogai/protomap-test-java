package com.acme.finance.revrec.performanceobligation.preference;

public record MinimumPerformanceObligationCheckpointAdjuster(
        double minimum) implements PerformanceObligationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
