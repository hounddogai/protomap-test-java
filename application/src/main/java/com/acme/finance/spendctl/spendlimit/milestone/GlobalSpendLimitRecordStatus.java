package com.acme.finance.spendctl.spendlimit.milestone;

/** Where a global spend limit record is in its life cycle. */
public enum GlobalSpendLimitRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    GlobalSpendLimitRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
