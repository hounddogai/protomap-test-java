package com.acme.finance.taxops.nexus.bundle;

import java.util.Map;

public record NameNexusManifestAdjuster(Map<String, Double> factors) implements NexusManifestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(NexusManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
