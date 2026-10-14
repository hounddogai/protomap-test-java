package com.acme.finance.closeops.reconciliation.milestone;

public record CapReconciliationEntryAdjuster(double cap) implements ReconciliationEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationEntry item, double value) {
        return Math.min(value, cap);
    }
}
