package com.acme.finance.fpna.planversion.threshold;

/** Where a plan version threshold is in its life cycle. */
public enum PlanVersionThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PlanVersionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
