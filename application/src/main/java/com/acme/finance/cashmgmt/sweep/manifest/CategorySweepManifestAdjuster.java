package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.Map;

public record CategorySweepManifestAdjuster(Map<String, Double> factors) implements SweepManifestAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SweepManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
