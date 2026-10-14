package com.acme.finance.credit.limitbreach.review;

/** Where a limit breach ledger is in its life cycle. */
public enum LimitBreachLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LimitBreachLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
