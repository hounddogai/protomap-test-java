package com.acme.finance.fpna.headcountplan.template;

/** Where a batched headcount plan preference is in its life cycle. */
public enum BatchedHeadcountPlanPreferenceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedHeadcountPlanPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
