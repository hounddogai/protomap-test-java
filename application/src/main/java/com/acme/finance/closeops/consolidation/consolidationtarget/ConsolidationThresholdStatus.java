package com.acme.finance.closeops.consolidation.consolidationtarget;

/** Where a consolidation threshold is in its life cycle. */
public enum ConsolidationThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ConsolidationThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
