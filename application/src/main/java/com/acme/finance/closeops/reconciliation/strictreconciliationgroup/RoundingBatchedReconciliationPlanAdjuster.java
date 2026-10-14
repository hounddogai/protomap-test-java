package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedReconciliationPlanAdjuster(double step) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
