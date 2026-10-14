package com.acme.finance.taxops.nexus.bundle;

public record MinimumNexusManifestAdjuster(double minimum) implements NexusManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
