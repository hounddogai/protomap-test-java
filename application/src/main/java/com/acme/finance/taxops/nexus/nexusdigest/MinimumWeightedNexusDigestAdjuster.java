package com.acme.finance.taxops.nexus.nexusdigest;

public record MinimumWeightedNexusDigestAdjuster(double minimum) implements WeightedNexusDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedNexusDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
