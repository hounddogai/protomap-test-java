package com.acme.finance.cashmgmt.liquidity.milestone;

/** Where a liquidity milestone is in its life cycle. */
public enum LiquidityMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
