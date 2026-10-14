package com.acme.finance.cashmgmt.liquidity.estimate;

/** Where a liquidity variance is in its life cycle. */
public enum LiquidityVarianceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
