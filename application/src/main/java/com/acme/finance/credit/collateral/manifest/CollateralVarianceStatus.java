package com.acme.finance.credit.collateral.manifest;

/** Where a collateral variance is in its life cycle. */
public enum CollateralVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CollateralVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
