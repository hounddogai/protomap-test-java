package com.acme.finance.closeops.elimination.cycle;

/** Where a elimination variance is in its life cycle. */
public enum EliminationVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    EliminationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
