package com.acme.finance.taxops.taxreturn.profile;

/** Where a global tax return ledger is in its life cycle. */
public enum GlobalTaxReturnLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalTaxReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
