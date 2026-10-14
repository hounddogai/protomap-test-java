package com.acme.finance.investor.distribution.adjustment;

public record MinimumDistributionBundleAdjuster(double minimum) implements DistributionBundleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
