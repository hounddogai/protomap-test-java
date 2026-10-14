package com.acme.finance.credit.collateral.bundle;

/** Where a batched collateral bundle is in its life cycle. */
public enum BatchedCollateralBundleStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedCollateralBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
