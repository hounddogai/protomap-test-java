package com.acme.finance.cashmgmt.liquidity.request;

/** Where a liquidity request is in its life cycle. */
public enum LiquidityRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LiquidityRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
