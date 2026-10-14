package com.acme.finance.fpna.planversion.recorditem;

/** Where a weighted plan version segment is in its life cycle. */
public enum WeightedPlanVersionSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedPlanVersionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
