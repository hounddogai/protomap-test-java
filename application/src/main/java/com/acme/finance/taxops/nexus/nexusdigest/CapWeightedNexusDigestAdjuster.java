package com.acme.finance.taxops.nexus.nexusdigest;

public record CapWeightedNexusDigestAdjuster(double cap) implements WeightedNexusDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedNexusDigest item, double value) {
        return Math.min(value, cap);
    }
}
