package com.acme.finance.cashmgmt.liquidity.tier;

/** Where a liquidity review is in its life cycle. */
public enum LiquidityReviewStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LiquidityReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
