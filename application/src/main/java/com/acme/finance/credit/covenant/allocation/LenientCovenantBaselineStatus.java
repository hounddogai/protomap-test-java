package com.acme.finance.credit.covenant.allocation;

/** Where a lenient covenant baseline is in its life cycle. */
public enum LenientCovenantBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientCovenantBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
