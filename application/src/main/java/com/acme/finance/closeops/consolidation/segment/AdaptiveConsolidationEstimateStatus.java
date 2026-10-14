package com.acme.finance.closeops.consolidation.segment;

/** Where a adaptive consolidation estimate is in its life cycle. */
public enum AdaptiveConsolidationEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveConsolidationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
