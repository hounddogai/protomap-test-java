package com.acme.finance.investor.distribution.review;

public record MinimumPendingDistributionOverrideAdjuster(double minimum) implements PendingDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingDistributionOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
