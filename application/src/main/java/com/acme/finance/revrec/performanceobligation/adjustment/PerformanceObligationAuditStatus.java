package com.acme.finance.revrec.performanceobligation.adjustment;

/** Where a performance obligation audit is in its life cycle. */
public enum PerformanceObligationAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PerformanceObligationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
