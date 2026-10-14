package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

/** Where a global consolidation rollup is in its life cycle. */
public enum GlobalConsolidationRollupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    GlobalConsolidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
