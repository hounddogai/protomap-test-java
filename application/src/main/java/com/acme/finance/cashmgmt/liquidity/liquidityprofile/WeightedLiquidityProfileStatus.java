package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

/** Where a weighted liquidity profile is in its life cycle. */
public enum WeightedLiquidityProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedLiquidityProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
