package com.acme.finance.investor.distribution.slot;

public record MinimumDistributionPreferenceAdjuster(double minimum) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
