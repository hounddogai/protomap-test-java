package com.acme.finance.cashmgmt.liquidity.target;

/** Where a liquidity target is in its life cycle. */
public enum LiquidityTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
