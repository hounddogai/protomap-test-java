package com.acme.finance.credit.covenant.milestone;

/** Where a fallback covenant assignment is in its life cycle. */
public enum FallbackCovenantAssignmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackCovenantAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
