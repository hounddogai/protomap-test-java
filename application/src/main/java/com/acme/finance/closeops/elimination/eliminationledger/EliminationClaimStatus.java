package com.acme.finance.closeops.elimination.eliminationledger;

/** Where a elimination claim is in its life cycle. */
public enum EliminationClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    EliminationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
