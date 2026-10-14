package com.acme.finance.investor.distribution.claim;

public record MinimumDistributionOverrideAdjuster(double minimum) implements DistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
