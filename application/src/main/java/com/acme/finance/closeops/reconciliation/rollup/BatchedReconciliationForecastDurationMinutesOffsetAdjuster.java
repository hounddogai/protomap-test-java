package com.acme.finance.closeops.reconciliation.rollup;

public record BatchedReconciliationForecastDurationMinutesOffsetAdjuster(
        double weight) implements BatchedReconciliationForecastStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BatchedReconciliationForecast item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
