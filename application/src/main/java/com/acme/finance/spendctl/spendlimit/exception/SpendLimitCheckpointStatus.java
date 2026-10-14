package com.acme.finance.spendctl.spendlimit.exception;

/** Where a spend limit checkpoint is in its life cycle. */
public enum SpendLimitCheckpointStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SpendLimitCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
