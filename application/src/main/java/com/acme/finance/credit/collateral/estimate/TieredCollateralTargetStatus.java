package com.acme.finance.credit.collateral.estimate;

/** Where a tiered collateral target is in its life cycle. */
public enum TieredCollateralTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredCollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
