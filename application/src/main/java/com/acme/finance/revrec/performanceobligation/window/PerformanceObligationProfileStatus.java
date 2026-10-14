package com.acme.finance.revrec.performanceobligation.window;

/** Where a performance obligation profile is in its life cycle. */
public enum PerformanceObligationProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PerformanceObligationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
