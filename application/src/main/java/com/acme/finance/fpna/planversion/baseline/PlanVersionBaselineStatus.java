package com.acme.finance.fpna.planversion.baseline;

/** Where a plan version baseline is in its life cycle. */
public enum PlanVersionBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PlanVersionBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
