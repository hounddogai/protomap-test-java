package com.acme.finance.closeops.elimination.preference;

/** Where a rolling elimination digest is in its life cycle. */
public enum RollingEliminationDigestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingEliminationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
