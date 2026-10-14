package com.acme.finance.taxops.taxreturn.audit;

/** Where a strict tax return audit is in its life cycle. */
public enum StrictTaxReturnAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictTaxReturnAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
