package com.acme.finance.closeops.consolidation.digest;

/** Where a consolidation allocation is in its life cycle. */
public enum ConsolidationAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ConsolidationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
