package com.acme.finance.closeops.accrual.accrualassignment;

/** Where a primary accrual assignment is in its life cycle. */
public enum PrimaryAccrualAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryAccrualAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
