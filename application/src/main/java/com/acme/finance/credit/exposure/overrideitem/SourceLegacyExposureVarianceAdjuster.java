package com.acme.finance.credit.exposure.overrideitem;

import java.util.Map;

public record SourceLegacyExposureVarianceAdjuster(Map<String, Double> factors) implements LegacyExposureVarianceStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LegacyExposureVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
