package com.acme.finance.investor.distribution.profile;

/** Where a scheduled distribution audit is in its life cycle. */
public enum ScheduledDistributionAuditStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledDistributionAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
