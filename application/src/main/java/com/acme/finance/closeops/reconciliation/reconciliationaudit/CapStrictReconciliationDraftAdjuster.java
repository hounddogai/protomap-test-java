package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record CapStrictReconciliationDraftAdjuster(double cap) implements StrictReconciliationDraftAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictReconciliationDraft item, double value) {
        return Math.min(value, cap);
    }
}
