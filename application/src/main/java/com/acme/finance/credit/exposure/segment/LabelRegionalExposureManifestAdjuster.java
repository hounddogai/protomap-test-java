package com.acme.finance.credit.exposure.segment;

import java.util.Map;

public record LabelRegionalExposureManifestAdjuster(
        Map<String, Double> factors) implements RegionalExposureManifestAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RegionalExposureManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
