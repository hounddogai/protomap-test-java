package com.acme.finance.fpna.planversion.policy;

/** Where a fallback plan version policy is in its life cycle. */
public enum FallbackPlanVersionPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackPlanVersionPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
