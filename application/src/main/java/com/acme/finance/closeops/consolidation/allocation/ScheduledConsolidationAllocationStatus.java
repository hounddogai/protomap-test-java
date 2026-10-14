package com.acme.finance.closeops.consolidation.allocation;

/** Where a scheduled consolidation allocation is in its life cycle. */
public enum ScheduledConsolidationAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledConsolidationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
