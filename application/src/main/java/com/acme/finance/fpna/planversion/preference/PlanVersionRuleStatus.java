package com.acme.finance.fpna.planversion.preference;

/** Where a plan version rule is in its life cycle. */
public enum PlanVersionRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PlanVersionRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
