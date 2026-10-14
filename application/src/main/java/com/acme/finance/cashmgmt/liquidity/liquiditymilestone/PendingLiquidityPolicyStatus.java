package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** Where a pending liquidity policy is in its life cycle. */
public enum PendingLiquidityPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingLiquidityPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
