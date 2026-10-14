package com.acme.finance.cashmgmt.liquidity.variance;

/** Where a capped liquidity variance is in its life cycle. */
public enum CappedLiquidityVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedLiquidityVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
