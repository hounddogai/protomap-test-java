package com.acme.finance.taxops.nexus.digest;

public record CapNexusDigestAdjuster(double cap) implements NexusDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusDigest item, double value) {
        return Math.min(value, cap);
    }
}
