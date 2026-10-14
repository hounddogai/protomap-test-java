package com.acme.finance.fpna.allocation.manifest;

public record CapTieredAllocationManifestAdjuster(double cap) implements TieredAllocationManifestAdjusterExtra {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredAllocationManifest item, double value) {
        return Math.min(value, cap);
    }
}
