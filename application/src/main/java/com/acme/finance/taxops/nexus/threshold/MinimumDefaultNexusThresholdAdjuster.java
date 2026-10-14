package com.acme.finance.taxops.nexus.threshold;

public record MinimumDefaultNexusThresholdAdjuster(double minimum) implements DefaultNexusThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultNexusThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
