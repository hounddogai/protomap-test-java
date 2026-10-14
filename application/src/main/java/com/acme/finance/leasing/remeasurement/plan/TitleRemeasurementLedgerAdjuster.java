package com.acme.finance.leasing.remeasurement.plan;

import java.util.Map;

public record TitleRemeasurementLedgerAdjuster(Map<String, Double> factors) implements RemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RemeasurementLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
