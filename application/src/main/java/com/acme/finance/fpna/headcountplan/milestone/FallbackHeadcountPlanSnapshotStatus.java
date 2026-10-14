package com.acme.finance.fpna.headcountplan.milestone;

/** Where a fallback headcount plan snapshot is in its life cycle. */
public enum FallbackHeadcountPlanSnapshotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackHeadcountPlanSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
