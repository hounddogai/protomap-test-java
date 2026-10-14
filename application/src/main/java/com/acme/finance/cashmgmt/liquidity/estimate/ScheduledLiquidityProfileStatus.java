package com.acme.finance.cashmgmt.liquidity.estimate;

/** Where a scheduled liquidity profile is in its life cycle. */
public enum ScheduledLiquidityProfileStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledLiquidityProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
