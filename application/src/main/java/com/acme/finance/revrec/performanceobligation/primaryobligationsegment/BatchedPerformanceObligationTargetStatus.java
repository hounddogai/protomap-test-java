package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

/** Where a batched performance obligation target is in its life cycle. */
public enum BatchedPerformanceObligationTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    BatchedPerformanceObligationTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
