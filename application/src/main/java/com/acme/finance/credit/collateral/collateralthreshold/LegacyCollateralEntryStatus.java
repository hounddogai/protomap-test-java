package com.acme.finance.credit.collateral.collateralthreshold;

/** Where a legacy collateral entry is in its life cycle. */
public enum LegacyCollateralEntryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyCollateralEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
