package com.acme.finance.closeops.consolidation.plan;

/** Where a consolidation window is in its life cycle. */
public enum ConsolidationWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ConsolidationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
