package com.acme.finance.cashmgmt.liquidity.group;

/** Where a liquidity group is in its life cycle. */
public enum LiquidityGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LiquidityGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
