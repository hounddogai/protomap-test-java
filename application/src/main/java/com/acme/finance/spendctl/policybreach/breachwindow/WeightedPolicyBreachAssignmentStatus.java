package com.acme.finance.spendctl.policybreach.breachwindow;

/** Where a weighted policy breach assignment is in its life cycle. */
public enum WeightedPolicyBreachAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedPolicyBreachAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
