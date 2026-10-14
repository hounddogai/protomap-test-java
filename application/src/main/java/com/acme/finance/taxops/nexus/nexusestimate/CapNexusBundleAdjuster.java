package com.acme.finance.taxops.nexus.nexusestimate;

public record CapNexusBundleAdjuster(double cap) implements NexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusBundle item, double value) {
        return Math.min(value, cap);
    }
}
