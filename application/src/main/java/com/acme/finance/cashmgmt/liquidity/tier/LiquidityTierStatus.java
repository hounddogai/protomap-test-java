package com.acme.finance.cashmgmt.liquidity.tier;

/** Where a liquidity tier is in its life cycle. */
public enum LiquidityTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LiquidityTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
