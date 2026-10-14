package com.acme.finance.leasing.renewal.assignment;

/** Where a renewal assignment is in its life cycle. */
public enum RenewalAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RenewalAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
