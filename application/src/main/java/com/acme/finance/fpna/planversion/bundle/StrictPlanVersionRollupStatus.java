package com.acme.finance.fpna.planversion.bundle;

/** Where a strict plan version rollup is in its life cycle. */
public enum StrictPlanVersionRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictPlanVersionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
