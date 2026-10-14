package com.acme.finance.cashmgmt.liquidity.profile;

/** Where a liquidity notice is in its life cycle. */
public enum LiquidityNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LiquidityNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
