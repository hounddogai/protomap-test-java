package com.acme.finance.taxops.nexus.checkpoint;

/** Where a nexus summary is in its life cycle. */
public enum NexusSummaryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    NexusSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
