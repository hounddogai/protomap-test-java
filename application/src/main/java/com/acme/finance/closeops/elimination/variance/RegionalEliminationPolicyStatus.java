package com.acme.finance.closeops.elimination.variance;

/** Where a regional elimination policy is in its life cycle. */
public enum RegionalEliminationPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalEliminationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
