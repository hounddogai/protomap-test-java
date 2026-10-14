package com.acme.finance.cashmgmt.liquidity.profile;

/** Where a liquidity exception is in its life cycle. */
public enum LiquidityExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LiquidityExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
