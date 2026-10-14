package com.acme.finance.closeops.consolidation.metric;

/** Where a consolidation metric is in its life cycle. */
public enum ConsolidationMetricStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ConsolidationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
