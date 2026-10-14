package com.acme.finance.taxops.taxreturn.returnaudit;

/** Where a fallback tax return audit is in its life cycle. */
public enum FallbackTaxReturnAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackTaxReturnAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
