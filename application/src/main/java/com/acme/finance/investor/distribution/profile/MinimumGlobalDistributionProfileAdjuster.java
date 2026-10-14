package com.acme.finance.investor.distribution.profile;

public record MinimumGlobalDistributionProfileAdjuster(double minimum) implements GlobalDistributionProfileStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalDistributionProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
