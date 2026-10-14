package com.acme.finance.credit.exposure.manifest;

import java.util.Map;

public record LabelExposureManifestAdjuster(Map<String, Double> factors) implements ExposureManifestAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ExposureManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
