package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedReconciliationForecastAdjuster(double step) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
