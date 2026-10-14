package com.acme.finance.leasing.rightofuse.preference;

/** Where a scheduled right of use allocation is in its life cycle. */
public enum ScheduledRightOfUseAllocationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledRightOfUseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
