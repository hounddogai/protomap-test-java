package com.acme.finance.leasing.remeasurement.mapping;

import java.util.Map;

public record LabelLenientRemeasurementRollupAdjuster(
        Map<String, Double> factors) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
