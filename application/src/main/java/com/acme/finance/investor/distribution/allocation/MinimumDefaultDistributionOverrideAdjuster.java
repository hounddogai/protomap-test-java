package com.acme.finance.investor.distribution.allocation;

public record MinimumDefaultDistributionOverrideAdjuster(double minimum) implements DefaultDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultDistributionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
