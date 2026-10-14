package com.acme.finance.regreport.filing.filingcheckpoint;

/** Where a capped filing assignment is in its life cycle. */
public enum CappedFilingAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedFilingAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
