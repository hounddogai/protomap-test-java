package com.acme.finance.cashmgmt.liquidity.digest;

/** Where a primary liquidity digest is in its life cycle. */
public enum PrimaryLiquidityDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryLiquidityDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
