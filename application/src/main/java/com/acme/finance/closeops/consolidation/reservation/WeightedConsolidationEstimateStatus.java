package com.acme.finance.closeops.consolidation.reservation;

/** Where a weighted consolidation estimate is in its life cycle. */
public enum WeightedConsolidationEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedConsolidationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
