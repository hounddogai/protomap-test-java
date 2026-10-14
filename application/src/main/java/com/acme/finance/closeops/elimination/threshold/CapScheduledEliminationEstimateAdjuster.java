package com.acme.finance.closeops.elimination.threshold;

public record CapScheduledEliminationEstimateAdjuster(double cap) implements ScheduledEliminationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledEliminationEstimate item, double value) {
        return Math.min(value, cap);
    }
}
