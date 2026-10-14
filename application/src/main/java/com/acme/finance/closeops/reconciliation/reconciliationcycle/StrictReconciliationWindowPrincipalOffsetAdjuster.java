package com.acme.finance.closeops.reconciliation.reconciliationcycle;

public record StrictReconciliationWindowPrincipalOffsetAdjuster(
        double weight) implements StrictReconciliationWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(StrictReconciliationWindow item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
