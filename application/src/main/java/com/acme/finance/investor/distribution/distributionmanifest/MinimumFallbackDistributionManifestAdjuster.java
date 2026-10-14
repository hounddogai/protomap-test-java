package com.acme.finance.investor.distribution.distributionmanifest;

public record MinimumFallbackDistributionManifestAdjuster(
        double minimum) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
