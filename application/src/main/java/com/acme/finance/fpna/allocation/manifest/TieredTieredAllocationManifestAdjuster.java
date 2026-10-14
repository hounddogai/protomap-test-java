package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

public record TieredTieredAllocationManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredAllocationManifestAdjusterExtra {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredAllocationManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
