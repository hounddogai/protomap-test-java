package com.acme.finance.investor.nav.threshold;

public record MinimumWeightedNavThresholdAdjuster(double minimum) implements WeightedNavThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedNavThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
