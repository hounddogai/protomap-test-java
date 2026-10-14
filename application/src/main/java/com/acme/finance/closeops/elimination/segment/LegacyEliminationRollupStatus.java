package com.acme.finance.closeops.elimination.segment;

/** Where a legacy elimination rollup is in its life cycle. */
public enum LegacyEliminationRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyEliminationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
