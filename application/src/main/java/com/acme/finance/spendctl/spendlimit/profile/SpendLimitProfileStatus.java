package com.acme.finance.spendctl.spendlimit.profile;

/** Where a spend limit profile is in its life cycle. */
public enum SpendLimitProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
