package com.acme.finance.investor.distribution.distributionmanifest;

public record CapLegacyDistributionEstimateAdjuster(double cap) implements LegacyDistributionEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyDistributionEstimate item, double value) {
        return Math.min(value, cap);
    }
}
