package com.acme.finance.closeops.accrual.rule;

/** Where a accrual assignment is in its life cycle. */
public enum AccrualAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AccrualAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
