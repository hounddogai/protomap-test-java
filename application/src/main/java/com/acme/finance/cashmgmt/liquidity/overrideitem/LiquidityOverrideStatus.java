package com.acme.finance.cashmgmt.liquidity.overrideitem;

/** Where a liquidity override is in its life cycle. */
public enum LiquidityOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
