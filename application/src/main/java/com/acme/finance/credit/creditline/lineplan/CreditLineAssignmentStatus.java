package com.acme.finance.credit.creditline.lineplan;

/** Where a credit line assignment is in its life cycle. */
public enum CreditLineAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
