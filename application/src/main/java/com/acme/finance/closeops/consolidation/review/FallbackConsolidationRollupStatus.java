package com.acme.finance.closeops.consolidation.review;

/** Where a fallback consolidation rollup is in its life cycle. */
public enum FallbackConsolidationRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackConsolidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
