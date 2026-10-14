package com.acme.finance.revrec.performanceobligation.obligationsegment;

/** Where a legacy performance obligation segment is in its life cycle. */
public enum LegacyPerformanceObligationSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyPerformanceObligationSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
