package com.acme.finance.closeops.elimination.threshold;

public record PercentScheduledEliminationEstimateAdjuster(
        double percent) implements ScheduledEliminationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledEliminationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
