package com.acme.finance.leasing.rightofuse.allocation;

/** Where a scheduled right of use metric is in its life cycle. */
public enum ScheduledRightOfUseMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledRightOfUseMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
