package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedReconciliationCycleAdjuster(double step) implements BatchedReconciliationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedReconciliationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
