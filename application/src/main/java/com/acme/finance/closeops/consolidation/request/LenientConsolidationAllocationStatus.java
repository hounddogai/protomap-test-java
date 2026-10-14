package com.acme.finance.closeops.consolidation.request;

/** Where a lenient consolidation allocation is in its life cycle. */
public enum LenientConsolidationAllocationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientConsolidationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
