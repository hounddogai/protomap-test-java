package com.acme.finance.credit.exposure.exposurebundle;

import java.util.Map;

public record CategoryExposureProfileAdjuster(Map<String, Double> factors) implements ExposureProfileAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ExposureProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
