package com.acme.finance.cashmgmt.liquidity.estimate;

/** Where a pending liquidity variance is in its life cycle. */
public enum PendingLiquidityVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingLiquidityVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
