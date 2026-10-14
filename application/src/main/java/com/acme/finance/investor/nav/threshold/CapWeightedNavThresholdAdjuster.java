package com.acme.finance.investor.nav.threshold;

public record CapWeightedNavThresholdAdjuster(double cap) implements WeightedNavThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedNavThreshold item, double value) {
        return Math.min(value, cap);
    }
}
