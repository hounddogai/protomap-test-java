package com.acme.finance.fpna.headcountplan.planledger;

/** Where a headcount plan bundle is in its life cycle. */
public enum HeadcountPlanBundleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    HeadcountPlanBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
