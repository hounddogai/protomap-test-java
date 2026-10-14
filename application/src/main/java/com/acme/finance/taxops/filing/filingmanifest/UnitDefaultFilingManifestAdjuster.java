package com.acme.finance.taxops.filing.filingmanifest;

import java.util.Map;

public record UnitDefaultFilingManifestAdjuster(Map<String, Double> factors) implements DefaultFilingManifestAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(DefaultFilingManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
