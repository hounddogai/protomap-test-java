package com.acme.finance.cashmgmt.liquidity.profile;

/** Where a liquidity preference is in its life cycle. */
public enum LiquidityPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LiquidityPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
