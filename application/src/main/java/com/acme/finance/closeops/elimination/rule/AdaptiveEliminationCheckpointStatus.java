package com.acme.finance.closeops.elimination.rule;

/** Where a adaptive elimination checkpoint is in its life cycle. */
public enum AdaptiveEliminationCheckpointStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveEliminationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
