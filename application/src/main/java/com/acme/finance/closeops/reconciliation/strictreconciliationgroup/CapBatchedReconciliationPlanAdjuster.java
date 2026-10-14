package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record CapBatchedReconciliationPlanAdjuster(double cap) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        return Math.min(value, cap);
    }
}
