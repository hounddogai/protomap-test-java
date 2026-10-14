package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.Map;

public record TitleExposureAdjustmentAdjuster(Map<String, Double> factors) implements ExposureAdjustmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ExposureAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
