package com.acme.finance.credit.creditline.assignment;

/** Where a weighted credit line assignment is in its life cycle. */
public enum WeightedCreditLineAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedCreditLineAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
