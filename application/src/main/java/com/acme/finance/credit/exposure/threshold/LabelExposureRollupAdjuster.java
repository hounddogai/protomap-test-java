package com.acme.finance.credit.exposure.threshold;

import java.util.Map;

public record LabelExposureRollupAdjuster(Map<String, Double> factors) implements ExposureRollupFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ExposureRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
