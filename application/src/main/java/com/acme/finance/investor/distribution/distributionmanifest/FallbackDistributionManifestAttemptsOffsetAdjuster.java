package com.acme.finance.investor.distribution.distributionmanifest;

public record FallbackDistributionManifestAttemptsOffsetAdjuster(
        double weight) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
