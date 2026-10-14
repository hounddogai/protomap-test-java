package com.acme.finance.credit.collateral.estimate;

/** Where a collateral target is in its life cycle. */
public enum CollateralTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
