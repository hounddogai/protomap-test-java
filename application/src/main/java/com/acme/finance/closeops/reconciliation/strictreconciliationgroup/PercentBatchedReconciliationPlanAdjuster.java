package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record PercentBatchedReconciliationPlanAdjuster(double percent) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
