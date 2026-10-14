package com.acme.finance.investor.allocation.cycle;

/** Where a scheduled allocation cycle is in its life cycle. */
public enum ScheduledAllocationCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledAllocationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
