package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record MinimumBatchedReconciliationPlanAdjuster(double minimum) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
