package com.acme.finance.investor.nav.rule;

/** Where a strict nav policy is in its life cycle. */
public enum StrictNavPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictNavPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
