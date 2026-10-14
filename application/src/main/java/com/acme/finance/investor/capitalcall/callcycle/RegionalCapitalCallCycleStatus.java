package com.acme.finance.investor.capitalcall.callcycle;

/** Where a regional capital call cycle is in its life cycle. */
public enum RegionalCapitalCallCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalCapitalCallCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
