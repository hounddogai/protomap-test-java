package com.acme.finance.credit.collateral.batch;

/** Where a fallback collateral plan is in its life cycle. */
public enum FallbackCollateralPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackCollateralPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
