package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

public record CapFallbackReconciliationDraftAdjuster(double cap) implements FallbackReconciliationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackReconciliationDraft item, double value) {
        return Math.min(value, cap);
    }
}
