package com.acme.finance.investor.capitalcall.agreement;

/** Where a manual capital call mapping is in its life cycle. */
public enum ManualCapitalCallMappingStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualCapitalCallMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
