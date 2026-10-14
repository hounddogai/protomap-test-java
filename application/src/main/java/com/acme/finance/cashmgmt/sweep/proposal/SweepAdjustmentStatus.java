package com.acme.finance.cashmgmt.sweep.proposal;

/** Where a sweep adjustment is in its life cycle. */
public enum SweepAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SweepAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
