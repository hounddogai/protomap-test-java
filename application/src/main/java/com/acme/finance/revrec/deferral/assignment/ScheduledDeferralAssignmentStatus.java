package com.acme.finance.revrec.deferral.assignment;

/** Where a scheduled deferral assignment is in its life cycle. */
public enum ScheduledDeferralAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledDeferralAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
