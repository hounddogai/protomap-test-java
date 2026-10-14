package com.acme.finance.spendctl.purchasecard.profile;

/** Where a purchase card ledger is in its life cycle. */
public enum PurchaseCardLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PurchaseCardLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
