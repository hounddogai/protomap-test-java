package com.acme.finance.fpna.planversion.reservation;

/** Where a plan version segment is in its life cycle. */
public enum PlanVersionSegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PlanVersionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
