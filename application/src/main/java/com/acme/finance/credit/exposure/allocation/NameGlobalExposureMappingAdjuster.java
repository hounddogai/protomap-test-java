package com.acme.finance.credit.exposure.allocation;

import java.util.Map;

public record NameGlobalExposureMappingAdjuster(Map<String, Double> factors) implements GlobalExposureMappingFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalExposureMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
