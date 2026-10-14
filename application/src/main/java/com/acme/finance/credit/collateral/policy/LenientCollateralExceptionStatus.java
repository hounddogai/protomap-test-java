package com.acme.finance.credit.collateral.policy;

/** Where a lenient collateral exception is in its life cycle. */
public enum LenientCollateralExceptionStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientCollateralExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
