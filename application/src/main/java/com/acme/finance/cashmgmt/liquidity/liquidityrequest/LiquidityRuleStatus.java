package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

/** Where a liquidity rule is in its life cycle. */
public enum LiquidityRuleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LiquidityRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
