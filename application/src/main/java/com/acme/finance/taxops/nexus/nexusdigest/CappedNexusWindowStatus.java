package com.acme.finance.taxops.nexus.nexusdigest;

/** Where a capped nexus window is in its life cycle. */
public enum CappedNexusWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedNexusWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
