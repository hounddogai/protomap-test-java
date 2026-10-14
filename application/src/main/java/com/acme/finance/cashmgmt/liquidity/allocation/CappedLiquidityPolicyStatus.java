package com.acme.finance.cashmgmt.liquidity.allocation;

/** Where a capped liquidity policy is in its life cycle. */
public enum CappedLiquidityPolicyStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedLiquidityPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
