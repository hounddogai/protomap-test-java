package com.acme.finance.closeops.consolidation.cycle;

/** Where a consolidation mapping is in its life cycle. */
public enum ConsolidationMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ConsolidationMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
