package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** Where a performance obligation policy is in its life cycle. */
public enum PerformanceObligationPolicyStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PerformanceObligationPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
