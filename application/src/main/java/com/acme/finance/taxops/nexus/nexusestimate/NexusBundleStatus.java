package com.acme.finance.taxops.nexus.nexusestimate;

/** Where a nexus bundle is in its life cycle. */
public enum NexusBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    NexusBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
