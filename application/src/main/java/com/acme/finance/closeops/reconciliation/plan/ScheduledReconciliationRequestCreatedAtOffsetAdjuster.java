package com.acme.finance.closeops.reconciliation.plan;

public record ScheduledReconciliationRequestCreatedAtOffsetAdjuster(
        double weight) implements ScheduledReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(ScheduledReconciliationRequest item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
