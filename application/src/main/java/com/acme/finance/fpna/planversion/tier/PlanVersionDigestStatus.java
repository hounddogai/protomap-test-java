package com.acme.finance.fpna.planversion.tier;

/** Where a plan version digest is in its life cycle. */
public enum PlanVersionDigestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PlanVersionDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
