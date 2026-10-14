package com.acme.finance.credit.collateral.baseline;

/** Where a collateral cycle is in its life cycle. */
public enum CollateralCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CollateralCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
