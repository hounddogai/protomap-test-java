package com.acme.finance.credit.collateral.recorditem;

/** Where a collateral override is in its life cycle. */
public enum CollateralOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CollateralOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
