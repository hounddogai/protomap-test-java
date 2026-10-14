package com.acme.finance.spendctl.spendlimit.profile;

/** Where a spend limit request is in its life cycle. */
public enum SpendLimitRequestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
