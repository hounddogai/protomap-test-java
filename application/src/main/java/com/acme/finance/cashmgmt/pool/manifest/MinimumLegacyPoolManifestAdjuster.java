package com.acme.finance.cashmgmt.pool.manifest;

public record MinimumLegacyPoolManifestAdjuster(double minimum) implements LegacyPoolManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyPoolManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
