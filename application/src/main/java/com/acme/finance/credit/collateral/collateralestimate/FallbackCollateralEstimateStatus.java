package com.acme.finance.credit.collateral.collateralestimate;

/** Where a fallback collateral estimate is in its life cycle. */
public enum FallbackCollateralEstimateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackCollateralEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
