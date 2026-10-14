package com.acme.finance.cashmgmt.liquidity.budget;

/** Where a liquidity schedule is in its life cycle. */
public enum LiquidityScheduleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    LiquidityScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
