package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record MinimumFallbackReconciliationDraftAdjuster(double minimum) implements FallbackReconciliationDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackReconciliationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
