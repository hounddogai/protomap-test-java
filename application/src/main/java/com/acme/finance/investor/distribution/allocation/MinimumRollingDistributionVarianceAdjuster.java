package com.acme.finance.investor.distribution.allocation;

public record MinimumRollingDistributionVarianceAdjuster(
        double minimum) implements RollingDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingDistributionVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
