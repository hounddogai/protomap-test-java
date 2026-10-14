package com.acme.finance.investor.distribution.rollup;

public record MinimumDistributionProfileAdjuster(double minimum) implements DistributionProfileStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
