package com.acme.finance.investor.distribution.assignment;

public record MinimumPrimaryDistributionTargetAdjuster(double minimum) implements PrimaryDistributionTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryDistributionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
