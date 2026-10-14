package com.acme.finance.credit.collateral.threshold;

/** Where a pending collateral threshold is in its life cycle. */
public enum PendingCollateralThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingCollateralThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
