package com.acme.finance.fpna.planversion.bundle;

/** Where a plan version bundle is in its life cycle. */
public enum PlanVersionBundleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PlanVersionBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
