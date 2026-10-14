package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

/** Where a lenient liquidity schedule is in its life cycle. */
public enum LenientLiquidityScheduleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientLiquidityScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
