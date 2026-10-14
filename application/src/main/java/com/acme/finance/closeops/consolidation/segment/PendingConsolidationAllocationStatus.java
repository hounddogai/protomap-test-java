package com.acme.finance.closeops.consolidation.segment;

/** Where a pending consolidation allocation is in its life cycle. */
public enum PendingConsolidationAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingConsolidationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
