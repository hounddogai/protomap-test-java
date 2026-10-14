package com.acme.finance.taxops.nexus.checkpoint;

/** Where a nexus checkpoint is in its life cycle. */
public enum NexusCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    NexusCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
