package com.acme.finance.fpna.planversion.proposal;

/** Where a primary plan version digest is in its life cycle. */
public enum PrimaryPlanVersionDigestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryPlanVersionDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
