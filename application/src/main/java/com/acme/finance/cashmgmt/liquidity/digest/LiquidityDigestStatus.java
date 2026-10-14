package com.acme.finance.cashmgmt.liquidity.digest;

/** Where a liquidity digest is in its life cycle. */
public enum LiquidityDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LiquidityDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
