package com.acme.finance.closeops.reconciliation.budget;

/** Where a reconciliation budget is in its life cycle. */
public enum ReconciliationBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReconciliationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
