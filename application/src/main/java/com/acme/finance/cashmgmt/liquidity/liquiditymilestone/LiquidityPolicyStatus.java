package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** Where a liquidity policy is in its life cycle. */
public enum LiquidityPolicyStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LiquidityPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
