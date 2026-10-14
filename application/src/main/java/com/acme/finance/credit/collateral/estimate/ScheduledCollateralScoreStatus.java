package com.acme.finance.credit.collateral.estimate;

/** Where a scheduled collateral score is in its life cycle. */
public enum ScheduledCollateralScoreStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledCollateralScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
