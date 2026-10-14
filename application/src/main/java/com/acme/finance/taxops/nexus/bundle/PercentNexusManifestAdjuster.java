package com.acme.finance.taxops.nexus.bundle;

public record PercentNexusManifestAdjuster(double percent) implements NexusManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
