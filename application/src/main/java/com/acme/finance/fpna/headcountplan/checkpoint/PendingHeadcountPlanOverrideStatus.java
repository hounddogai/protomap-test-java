package com.acme.finance.fpna.headcountplan.checkpoint;

/** Where a pending headcount plan override is in its life cycle. */
public enum PendingHeadcountPlanOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingHeadcountPlanOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
