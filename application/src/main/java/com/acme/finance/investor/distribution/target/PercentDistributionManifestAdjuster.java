package com.acme.finance.investor.distribution.target;

public record PercentDistributionManifestAdjuster(double percent) implements DistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
