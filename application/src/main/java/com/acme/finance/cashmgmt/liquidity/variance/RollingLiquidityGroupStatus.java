package com.acme.finance.cashmgmt.liquidity.variance;

/** Where a rolling liquidity group is in its life cycle. */
public enum RollingLiquidityGroupStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingLiquidityGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
