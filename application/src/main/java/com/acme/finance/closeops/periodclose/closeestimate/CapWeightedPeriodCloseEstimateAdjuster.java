package com.acme.finance.closeops.periodclose.closeestimate;

public record CapWeightedPeriodCloseEstimateAdjuster(double cap) implements WeightedPeriodCloseEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPeriodCloseEstimate item, double value) {
        return Math.min(value, cap);
    }
}
