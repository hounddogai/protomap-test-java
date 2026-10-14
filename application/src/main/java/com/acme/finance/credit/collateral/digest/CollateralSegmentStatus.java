package com.acme.finance.credit.collateral.digest;

/** Where a collateral segment is in its life cycle. */
public enum CollateralSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CollateralSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
