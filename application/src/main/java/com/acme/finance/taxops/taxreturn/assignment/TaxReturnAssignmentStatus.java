package com.acme.finance.taxops.taxreturn.assignment;

/** Where a tax return assignment is in its life cycle. */
public enum TaxReturnAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TaxReturnAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
