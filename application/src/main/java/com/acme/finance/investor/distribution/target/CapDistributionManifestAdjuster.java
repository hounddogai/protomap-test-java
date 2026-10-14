package com.acme.finance.investor.distribution.target;

public record CapDistributionManifestAdjuster(double cap) implements DistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionManifest item, double value) {
        return Math.min(value, cap);
    }
}
