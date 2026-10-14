package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;

public record TieredBatchedReconciliationForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
