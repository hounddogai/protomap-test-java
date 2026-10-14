package com.acme.finance.fpna.planversion.variance;

/** Where a plan version override is in its life cycle. */
public enum PlanVersionOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PlanVersionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
