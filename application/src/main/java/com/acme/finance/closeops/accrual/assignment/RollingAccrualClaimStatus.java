package com.acme.finance.closeops.accrual.assignment;

/** Where a rolling accrual claim is in its life cycle. */
public enum RollingAccrualClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingAccrualClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
