package com.acme.finance.cashmgmt.liquidity.group;

/** Where a legacy liquidity threshold is in its life cycle. */
public enum LegacyLiquidityThresholdStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyLiquidityThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
