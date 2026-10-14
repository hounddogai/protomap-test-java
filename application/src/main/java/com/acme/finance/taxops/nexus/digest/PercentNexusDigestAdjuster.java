package com.acme.finance.taxops.nexus.digest;

public record PercentNexusDigestAdjuster(double percent) implements NexusDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
