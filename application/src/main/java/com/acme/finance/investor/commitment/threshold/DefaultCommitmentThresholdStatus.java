package com.acme.finance.investor.commitment.threshold;

/** Where a default commitment threshold is in its life cycle. */
public enum DefaultCommitmentThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultCommitmentThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
