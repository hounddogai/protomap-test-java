package com.acme.finance.leasing.remeasurement.baseline;

import java.util.Map;

public record CategoryWeightedRemeasurementBaselineAdjuster(
        Map<String, Double> factors) implements WeightedRemeasurementBaselineModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(WeightedRemeasurementBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
