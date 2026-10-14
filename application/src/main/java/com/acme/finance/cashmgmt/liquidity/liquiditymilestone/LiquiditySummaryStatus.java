package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** Where a liquidity summary is in its life cycle. */
public enum LiquiditySummaryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LiquiditySummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
