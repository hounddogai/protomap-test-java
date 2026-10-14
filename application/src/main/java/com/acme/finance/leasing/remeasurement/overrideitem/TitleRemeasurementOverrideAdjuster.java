package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.Map;

public record TitleRemeasurementOverrideAdjuster(Map<String, Double> factors) implements RemeasurementOverrideFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RemeasurementOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
