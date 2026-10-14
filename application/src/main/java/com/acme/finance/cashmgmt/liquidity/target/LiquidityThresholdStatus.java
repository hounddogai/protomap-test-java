package com.acme.finance.cashmgmt.liquidity.target;

/** Where a liquidity threshold is in its life cycle. */
public enum LiquidityThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LiquidityThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
