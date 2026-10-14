package com.acme.finance.leasing.remeasurement.template;

import java.util.Map;

public record NameWeightedRemeasurementLedgerAdjuster(
        Map<String, Double> factors) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
