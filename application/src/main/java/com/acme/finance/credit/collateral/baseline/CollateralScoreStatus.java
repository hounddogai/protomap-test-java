package com.acme.finance.credit.collateral.baseline;

/** Where a collateral score is in its life cycle. */
public enum CollateralScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CollateralScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
