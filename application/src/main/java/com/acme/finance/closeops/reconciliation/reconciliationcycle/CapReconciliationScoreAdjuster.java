package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record CapReconciliationScoreAdjuster(double cap) implements ReconciliationScoreStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationScore item, double value) {
        return Math.min(value, cap);
    }
}
