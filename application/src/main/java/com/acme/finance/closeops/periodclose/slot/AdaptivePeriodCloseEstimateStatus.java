package com.acme.finance.closeops.periodclose.slot;

/** Where a adaptive period close estimate is in its life cycle. */
public enum AdaptivePeriodCloseEstimateStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptivePeriodCloseEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
