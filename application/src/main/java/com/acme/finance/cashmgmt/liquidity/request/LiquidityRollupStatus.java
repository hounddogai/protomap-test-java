package com.acme.finance.cashmgmt.liquidity.request;

/** Where a liquidity rollup is in its life cycle. */
public enum LiquidityRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
