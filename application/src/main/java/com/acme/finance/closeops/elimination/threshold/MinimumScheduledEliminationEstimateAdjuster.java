package com.acme.finance.closeops.elimination.threshold;

public record MinimumScheduledEliminationEstimateAdjuster(
        double minimum) implements ScheduledEliminationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledEliminationEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
