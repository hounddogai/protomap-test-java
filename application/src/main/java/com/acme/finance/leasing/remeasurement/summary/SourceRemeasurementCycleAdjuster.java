package com.acme.finance.leasing.remeasurement.summary;

import java.util.Map;

public record SourceRemeasurementCycleAdjuster(Map<String, Double> factors) implements RemeasurementCycleAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RemeasurementCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
