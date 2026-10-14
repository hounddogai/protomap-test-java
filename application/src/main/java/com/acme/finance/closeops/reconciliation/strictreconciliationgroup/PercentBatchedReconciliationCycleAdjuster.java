package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record PercentBatchedReconciliationCycleAdjuster(double percent) implements BatchedReconciliationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedReconciliationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
