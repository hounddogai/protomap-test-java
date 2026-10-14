package com.acme.finance.revrec.performanceobligation.milestone;

/** Where a performance obligation milestone is in its life cycle. */
public enum PerformanceObligationMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PerformanceObligationMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
