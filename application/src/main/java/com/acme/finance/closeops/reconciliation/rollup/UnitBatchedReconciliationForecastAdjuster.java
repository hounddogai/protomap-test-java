package com.acme.finance.closeops.reconciliation.rollup;

import java.util.Map;

public record UnitBatchedReconciliationForecastAdjuster(
        Map<String, Double> factors) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
