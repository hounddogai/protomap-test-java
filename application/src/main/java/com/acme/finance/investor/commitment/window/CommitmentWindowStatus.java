package com.acme.finance.investor.commitment.window;

/** Where a commitment window is in its life cycle. */
public enum CommitmentWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CommitmentWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
