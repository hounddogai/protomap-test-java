package com.acme.finance.closeops.consolidation.plan;

/** Where a pending consolidation claim is in its life cycle. */
public enum PendingConsolidationClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingConsolidationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
