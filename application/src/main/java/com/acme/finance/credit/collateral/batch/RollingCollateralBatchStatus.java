package com.acme.finance.credit.collateral.batch;

/** Where a rolling collateral batch is in its life cycle. */
public enum RollingCollateralBatchStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingCollateralBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
