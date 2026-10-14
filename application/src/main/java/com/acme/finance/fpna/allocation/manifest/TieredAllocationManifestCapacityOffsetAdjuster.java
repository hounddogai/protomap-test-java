package com.acme.finance.fpna.allocation.manifest;

public record TieredAllocationManifestCapacityOffsetAdjuster(
        double weight) implements TieredAllocationManifestAdjusterExtra {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(TieredAllocationManifest item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
