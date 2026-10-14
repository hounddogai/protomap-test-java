package com.acme.finance.fpna.planversion.variance;

/** Where a plan version metric is in its life cycle. */
public enum PlanVersionMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PlanVersionMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
