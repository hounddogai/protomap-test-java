package com.acme.finance.cashmgmt.pool.score;

/** Where a manual pool score is in its life cycle. */
public enum ManualPoolScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualPoolScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
