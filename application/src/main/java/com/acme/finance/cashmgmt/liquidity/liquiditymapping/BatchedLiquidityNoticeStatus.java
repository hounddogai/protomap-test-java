package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

/** Where a batched liquidity notice is in its life cycle. */
public enum BatchedLiquidityNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedLiquidityNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
