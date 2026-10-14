package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.Map;

public record CategoryForecastManifestAdjuster(Map<String, Double> factors) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
