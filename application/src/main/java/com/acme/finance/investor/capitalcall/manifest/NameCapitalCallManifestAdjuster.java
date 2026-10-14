package com.acme.finance.investor.capitalcall.manifest;

import java.util.Map;

public record NameCapitalCallManifestAdjuster(Map<String, Double> factors) implements CapitalCallManifestAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CapitalCallManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
