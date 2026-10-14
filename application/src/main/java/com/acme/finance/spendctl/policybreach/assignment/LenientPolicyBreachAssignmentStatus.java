package com.acme.finance.spendctl.policybreach.assignment;

/** Where a lenient policy breach assignment is in its life cycle. */
public enum LenientPolicyBreachAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientPolicyBreachAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
