package com.acme.finance.taxops.nexus.bundle;

public record CapNexusManifestAdjuster(double cap) implements NexusManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusManifest item, double value) {
        return Math.min(value, cap);
    }
}
