package com.acme.finance.credit.creditline.segment;

/** Where a scheduled credit line manifest is in its life cycle. */
public enum ScheduledCreditLineManifestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledCreditLineManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
