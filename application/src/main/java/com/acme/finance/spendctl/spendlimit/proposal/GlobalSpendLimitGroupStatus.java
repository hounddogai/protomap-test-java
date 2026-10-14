package com.acme.finance.spendctl.spendlimit.proposal;

/** Where a global spend limit group is in its life cycle. */
public enum GlobalSpendLimitGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalSpendLimitGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
