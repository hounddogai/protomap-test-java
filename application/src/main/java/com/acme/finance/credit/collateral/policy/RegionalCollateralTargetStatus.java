package com.acme.finance.credit.collateral.policy;

/** Where a regional collateral target is in its life cycle. */
public enum RegionalCollateralTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalCollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
