package com.acme.finance.revrec.performanceobligation.window;

/** Where a performance obligation window is in its life cycle. */
public enum PerformanceObligationWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PerformanceObligationWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
