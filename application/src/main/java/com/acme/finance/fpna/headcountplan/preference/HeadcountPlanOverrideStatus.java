package com.acme.finance.fpna.headcountplan.preference;

/** Where a headcount plan override is in its life cycle. */
public enum HeadcountPlanOverrideStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    HeadcountPlanOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
