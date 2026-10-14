package com.acme.finance.closeops.periodclose.digest;

/** Where a scheduled period close allocation is in its life cycle. */
public enum ScheduledPeriodCloseAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledPeriodCloseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
