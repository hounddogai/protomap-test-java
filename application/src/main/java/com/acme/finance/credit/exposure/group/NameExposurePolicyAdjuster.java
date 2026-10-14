package com.acme.finance.credit.exposure.group;

import java.util.Map;

public record NameExposurePolicyAdjuster(Map<String, Double> factors) implements ExposurePolicyAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ExposurePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
