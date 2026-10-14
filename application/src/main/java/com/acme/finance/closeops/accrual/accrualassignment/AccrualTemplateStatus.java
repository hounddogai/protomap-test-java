package com.acme.finance.closeops.accrual.accrualassignment;

/** Where a accrual template is in its life cycle. */
public enum AccrualTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AccrualTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
