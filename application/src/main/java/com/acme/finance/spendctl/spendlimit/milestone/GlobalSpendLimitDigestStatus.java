package com.acme.finance.spendctl.spendlimit.milestone;

/** Where a global spend limit digest is in its life cycle. */
public enum GlobalSpendLimitDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalSpendLimitDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
