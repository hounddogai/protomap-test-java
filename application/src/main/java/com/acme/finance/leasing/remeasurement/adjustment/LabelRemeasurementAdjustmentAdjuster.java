package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.Map;

public record LabelRemeasurementAdjustmentAdjuster(Map<String, Double> factors) implements RemeasurementAdjustmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RemeasurementAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
