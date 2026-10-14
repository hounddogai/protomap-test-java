package com.acme.finance.fpna.planversion.preference;

/** Where a strict plan version threshold is in its life cycle. */
public enum StrictPlanVersionThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictPlanVersionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
