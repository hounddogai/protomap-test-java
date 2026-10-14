package com.acme.finance.credit.collateral.agreement;

/** Where a collateral review is in its life cycle. */
public enum CollateralReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CollateralReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
