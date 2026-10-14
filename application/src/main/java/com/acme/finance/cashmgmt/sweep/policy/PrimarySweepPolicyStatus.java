package com.acme.finance.cashmgmt.sweep.policy;

/** Where a primary sweep policy is in its life cycle. */
public enum PrimarySweepPolicyStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimarySweepPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
