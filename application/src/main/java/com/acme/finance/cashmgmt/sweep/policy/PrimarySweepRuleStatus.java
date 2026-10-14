package com.acme.finance.cashmgmt.sweep.policy;

/** Where a primary sweep rule is in its life cycle. */
public enum PrimarySweepRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimarySweepRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
