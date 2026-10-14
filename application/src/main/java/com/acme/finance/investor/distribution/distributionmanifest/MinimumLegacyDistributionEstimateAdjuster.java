package com.acme.finance.investor.distribution.distributionmanifest;

public record MinimumLegacyDistributionEstimateAdjuster(double minimum) implements LegacyDistributionEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyDistributionEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
