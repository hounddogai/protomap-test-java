package com.acme.finance.revrec.performanceobligation.budget;

/** Where a fallback performance obligation exception is in its life cycle. */
public enum FallbackPerformanceObligationExceptionStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackPerformanceObligationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
