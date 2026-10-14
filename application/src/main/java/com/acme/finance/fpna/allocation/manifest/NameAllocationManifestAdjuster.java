package com.acme.finance.fpna.allocation.manifest;

import java.util.Map;

public record NameAllocationManifestAdjuster(Map<String, Double> factors) implements AllocationManifestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AllocationManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
