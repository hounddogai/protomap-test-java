package com.acme.finance.closeops.accrual.manifest;

/** Where a weighted accrual audit is in its life cycle. */
public enum WeightedAccrualAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedAccrualAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
