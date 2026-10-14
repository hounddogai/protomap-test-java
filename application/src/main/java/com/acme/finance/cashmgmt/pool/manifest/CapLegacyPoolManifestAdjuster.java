package com.acme.finance.cashmgmt.pool.manifest;

public record CapLegacyPoolManifestAdjuster(double cap) implements LegacyPoolManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPoolManifest item, double value) {
        return Math.min(value, cap);
    }
}
