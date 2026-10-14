package com.acme.finance.cashmgmt.liquidity.mapping;

/** Where a regional liquidity exception is in its life cycle. */
public enum RegionalLiquidityExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RegionalLiquidityExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
