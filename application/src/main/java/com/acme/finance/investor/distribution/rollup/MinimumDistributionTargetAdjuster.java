package com.acme.finance.investor.distribution.rollup;

public record MinimumDistributionTargetAdjuster(double minimum) implements DistributionTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
