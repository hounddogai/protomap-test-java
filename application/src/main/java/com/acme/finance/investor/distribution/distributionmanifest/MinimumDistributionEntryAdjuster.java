package com.acme.finance.investor.distribution.distributionmanifest;

public record MinimumDistributionEntryAdjuster(double minimum) implements DistributionEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
