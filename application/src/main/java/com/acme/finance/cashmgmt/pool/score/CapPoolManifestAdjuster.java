package com.acme.finance.cashmgmt.pool.score;

public record CapPoolManifestAdjuster(double cap) implements PoolManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolManifest item, double value) {
        return Math.min(value, cap);
    }
}
