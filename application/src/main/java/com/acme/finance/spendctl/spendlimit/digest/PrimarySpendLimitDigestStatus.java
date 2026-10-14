package com.acme.finance.spendctl.spendlimit.digest;

/** Where a primary spend limit digest is in its life cycle. */
public enum PrimarySpendLimitDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimarySpendLimitDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
