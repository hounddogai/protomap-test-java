package com.acme.finance.investor.distribution.batch;

public record CapRegionalDistributionManifestAdjuster(double cap) implements RegionalDistributionManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalDistributionManifest item, double value) {
        return Math.min(value, cap);
    }
}
