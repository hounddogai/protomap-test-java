package com.acme.finance.closeops.elimination.window;

/** Where a elimination exception is in its life cycle. */
public enum EliminationExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    EliminationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
