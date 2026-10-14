package com.acme.finance.revrec.performanceobligation.window;

/** Where a performance obligation manifest is in its life cycle. */
public enum PerformanceObligationManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PerformanceObligationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
