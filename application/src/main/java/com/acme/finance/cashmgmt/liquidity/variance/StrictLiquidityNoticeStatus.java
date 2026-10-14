package com.acme.finance.cashmgmt.liquidity.variance;

/** Where a strict liquidity notice is in its life cycle. */
public enum StrictLiquidityNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictLiquidityNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
