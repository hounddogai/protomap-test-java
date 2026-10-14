package com.acme.finance.cashmgmt.liquidity.milestone;

/** Where a liquidity cycle is in its life cycle. */
public enum LiquidityCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LiquidityCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
