package com.acme.finance.spendctl.spendlimit.bundle;

/** Where a spend limit snapshot is in its life cycle. */
public enum SpendLimitSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
