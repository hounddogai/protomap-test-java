package com.acme.finance.credit.exposure.exposuresegment;

import java.util.Map;

public record NameLenientExposureManifestAdjuster(Map<String, Double> factors) implements LenientExposureManifestStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientExposureManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
