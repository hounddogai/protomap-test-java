package com.acme.finance.investor.distribution.budget;

public record MinimumStrictDistributionOverrideAdjuster(double minimum) implements StrictDistributionOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictDistributionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
