package com.acme.finance.closeops.consolidation.quota;

/** Where a seasonal consolidation rollup is in its life cycle. */
public enum SeasonalConsolidationRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalConsolidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
