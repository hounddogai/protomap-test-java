package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record BatchedReconciliationCycleLimitOffsetAdjuster(
        double weight) implements BatchedReconciliationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(BatchedReconciliationCycle item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
