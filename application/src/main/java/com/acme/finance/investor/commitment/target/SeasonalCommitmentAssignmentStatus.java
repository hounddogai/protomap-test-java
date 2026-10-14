package com.acme.finance.investor.commitment.target;

/** Where a seasonal commitment assignment is in its life cycle. */
public enum SeasonalCommitmentAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalCommitmentAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
