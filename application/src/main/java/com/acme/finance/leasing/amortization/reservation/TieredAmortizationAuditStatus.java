package com.acme.finance.leasing.amortization.reservation;

/** Where a tiered amortization audit is in its life cycle. */
public enum TieredAmortizationAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredAmortizationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
