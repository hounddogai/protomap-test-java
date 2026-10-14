package com.acme.finance.cashmgmt.liquidity.target;

/** Where a liquidity score is in its life cycle. */
public enum LiquidityScoreStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
