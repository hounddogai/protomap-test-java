package com.acme.finance.investor.capitalcall.ledger;

/** Where a strict capital call mapping is in its life cycle. */
public enum StrictCapitalCallMappingStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictCapitalCallMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
