package com.acme.finance.closeops.consolidation.allocation;

/** Where a fallback consolidation allocation is in its life cycle. */
public enum FallbackConsolidationAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackConsolidationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
