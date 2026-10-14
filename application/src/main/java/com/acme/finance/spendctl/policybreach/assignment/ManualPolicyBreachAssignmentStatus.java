package com.acme.finance.spendctl.policybreach.assignment;

/** Where a manual policy breach assignment is in its life cycle. */
public enum ManualPolicyBreachAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ManualPolicyBreachAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
