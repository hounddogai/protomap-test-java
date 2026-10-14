package com.acme.finance.closeops.reconciliation.rollup;

public record ReconciliationRollupAttemptsOffsetAdjuster(double weight) implements ReconciliationRollupStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(ReconciliationRollup item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
