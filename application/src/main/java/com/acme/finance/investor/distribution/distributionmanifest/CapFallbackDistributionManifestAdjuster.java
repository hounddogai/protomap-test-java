package com.acme.finance.investor.distribution.distributionmanifest;

public record CapFallbackDistributionManifestAdjuster(double cap) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        return Math.min(value, cap);
    }
}
