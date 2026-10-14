package com.acme.finance.taxops.nexus.bundle;

import java.util.Map;

public record CountryAdaptiveNexusBundleAdjuster(Map<String, Double> factors) implements AdaptiveNexusBundleAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AdaptiveNexusBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
