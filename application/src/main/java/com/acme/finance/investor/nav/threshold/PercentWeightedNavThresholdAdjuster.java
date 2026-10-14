package com.acme.finance.investor.nav.threshold;

public record PercentWeightedNavThresholdAdjuster(double percent) implements WeightedNavThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedNavThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
