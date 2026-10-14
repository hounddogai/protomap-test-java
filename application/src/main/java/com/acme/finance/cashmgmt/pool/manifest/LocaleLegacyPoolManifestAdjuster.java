package com.acme.finance.cashmgmt.pool.manifest;

import java.util.Map;

public record LocaleLegacyPoolManifestAdjuster(Map<String, Double> factors) implements LegacyPoolManifestFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(LegacyPoolManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
