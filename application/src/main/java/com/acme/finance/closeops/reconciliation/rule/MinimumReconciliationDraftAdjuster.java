package com.acme.finance.closeops.reconciliation.rule;

public record MinimumReconciliationDraftAdjuster(double minimum) implements ReconciliationDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
