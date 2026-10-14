package com.acme.finance.credit.collateral.collateralbundle;

/** Where a global collateral bundle is in its life cycle. */
public enum GlobalCollateralBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalCollateralBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
