package com.acme.finance.closeops.consolidation.reservation;

/** Where a manual consolidation rollup is in its life cycle. */
public enum ManualConsolidationRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ManualConsolidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
