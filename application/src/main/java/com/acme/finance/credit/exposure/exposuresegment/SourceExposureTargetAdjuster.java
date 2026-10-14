package com.acme.finance.credit.exposure.exposuresegment;

import java.util.Map;

public record SourceExposureTargetAdjuster(Map<String, Double> factors) implements ExposureTargetAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ExposureTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
