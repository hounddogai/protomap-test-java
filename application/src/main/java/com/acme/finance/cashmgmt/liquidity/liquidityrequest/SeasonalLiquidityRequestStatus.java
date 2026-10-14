package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

/** Where a seasonal liquidity request is in its life cycle. */
public enum SeasonalLiquidityRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalLiquidityRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
