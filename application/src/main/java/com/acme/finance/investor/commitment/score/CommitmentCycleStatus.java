package com.acme.finance.investor.commitment.score;

/** Where a commitment cycle is in its life cycle. */
public enum CommitmentCycleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CommitmentCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
