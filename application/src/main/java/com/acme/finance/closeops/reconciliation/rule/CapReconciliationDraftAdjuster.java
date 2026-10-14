package com.acme.finance.closeops.reconciliation.rule;

public record CapReconciliationDraftAdjuster(double cap) implements ReconciliationDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationDraft item, double value) {
        return Math.min(value, cap);
    }
}
