package com.acme.finance.fpna.headcountplan.ledger;

/** Where a headcount plan metric is in its life cycle. */
public enum HeadcountPlanMetricStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    HeadcountPlanMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
