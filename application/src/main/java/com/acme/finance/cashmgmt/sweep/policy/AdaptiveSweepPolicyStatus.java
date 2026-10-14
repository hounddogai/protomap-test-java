package com.acme.finance.cashmgmt.sweep.policy;

/** Where a adaptive sweep policy is in its life cycle. */
public enum AdaptiveSweepPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveSweepPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
