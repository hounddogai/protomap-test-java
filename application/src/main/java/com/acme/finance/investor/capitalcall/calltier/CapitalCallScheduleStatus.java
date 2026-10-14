package com.acme.finance.investor.capitalcall.calltier;

/** Where a capital call schedule is in its life cycle. */
public enum CapitalCallScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CapitalCallScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
