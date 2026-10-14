package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public record MinimumReconciliationBatchAdjuster(double minimum) implements ReconciliationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
