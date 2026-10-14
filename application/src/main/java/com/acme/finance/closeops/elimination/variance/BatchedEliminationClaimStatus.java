package com.acme.finance.closeops.elimination.variance;

/** Where a batched elimination claim is in its life cycle. */
public enum BatchedEliminationClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedEliminationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
