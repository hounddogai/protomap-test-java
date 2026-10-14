package com.acme.finance.closeops.consolidation.segment;

/** Where a consolidation segment is in its life cycle. */
public enum ConsolidationSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ConsolidationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
