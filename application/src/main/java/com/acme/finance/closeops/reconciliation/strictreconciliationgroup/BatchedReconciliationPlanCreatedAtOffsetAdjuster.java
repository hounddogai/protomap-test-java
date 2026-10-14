package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record BatchedReconciliationPlanCreatedAtOffsetAdjuster(
        double weight) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
