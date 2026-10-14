package com.acme.finance.taxops.nexus.nexusdigest;

public record PercentWeightedNexusDigestAdjuster(double percent) implements WeightedNexusDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedNexusDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
