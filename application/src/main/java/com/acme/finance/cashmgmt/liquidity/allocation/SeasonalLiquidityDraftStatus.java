package com.acme.finance.cashmgmt.liquidity.allocation;

/** Where a seasonal liquidity draft is in its life cycle. */
public enum SeasonalLiquidityDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalLiquidityDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
