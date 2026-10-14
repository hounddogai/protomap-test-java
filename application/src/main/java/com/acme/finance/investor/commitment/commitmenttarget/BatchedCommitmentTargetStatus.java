package com.acme.finance.investor.commitment.commitmenttarget;

/** Where a batched commitment target is in its life cycle. */
public enum BatchedCommitmentTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedCommitmentTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
