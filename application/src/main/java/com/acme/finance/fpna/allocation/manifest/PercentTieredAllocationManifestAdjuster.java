package com.acme.finance.fpna.allocation.manifest;

public record PercentTieredAllocationManifestAdjuster(double percent) implements TieredAllocationManifestAdjusterExtra {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredAllocationManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
