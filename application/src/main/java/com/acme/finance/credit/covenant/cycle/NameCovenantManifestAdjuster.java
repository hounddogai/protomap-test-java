package com.acme.finance.credit.covenant.cycle;

import java.util.Map;

public record NameCovenantManifestAdjuster(Map<String, Double> factors) implements CovenantManifestAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
