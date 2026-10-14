package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record CapStrictReconciliationWindowAdjuster(double cap) implements StrictReconciliationWindowAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictReconciliationWindow item, double value) {
        return Math.min(value, cap);
    }
}
