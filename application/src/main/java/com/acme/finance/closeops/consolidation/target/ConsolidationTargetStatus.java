package com.acme.finance.closeops.consolidation.target;

/** Where a consolidation target is in its life cycle. */
public enum ConsolidationTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ConsolidationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
