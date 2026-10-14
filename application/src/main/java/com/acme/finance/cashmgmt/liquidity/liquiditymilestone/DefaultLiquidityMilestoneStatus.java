package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

/** Where a default liquidity milestone is in its life cycle. */
public enum DefaultLiquidityMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultLiquidityMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
