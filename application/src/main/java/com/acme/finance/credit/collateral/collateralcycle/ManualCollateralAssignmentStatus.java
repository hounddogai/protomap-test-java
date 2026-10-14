package com.acme.finance.credit.collateral.collateralcycle;

/** Where a manual collateral assignment is in its life cycle. */
public enum ManualCollateralAssignmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualCollateralAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
