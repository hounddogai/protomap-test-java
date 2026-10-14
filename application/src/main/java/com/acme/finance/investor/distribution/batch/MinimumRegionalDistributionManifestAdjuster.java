package com.acme.finance.investor.distribution.batch;

public record MinimumRegionalDistributionManifestAdjuster(
        double minimum) implements RegionalDistributionManifestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalDistributionManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
