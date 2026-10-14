package com.acme.finance.cashmgmt.cashposition.positionrule;

/** Where a batched cash position adjustment is in its life cycle. */
public enum BatchedCashPositionAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedCashPositionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
