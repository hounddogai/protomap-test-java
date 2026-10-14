package com.acme.finance.leasing.remeasurement.template;

import java.util.Map;

public record NameRemeasurementBatchAdjuster(Map<String, Double> factors) implements RemeasurementBatchAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RemeasurementBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
