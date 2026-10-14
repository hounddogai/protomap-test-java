package com.acme.finance.closeops.reconciliation.rollup;

public record CapBatchedReconciliationForecastAdjuster(double cap) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        return Math.min(value, cap);
    }
}
