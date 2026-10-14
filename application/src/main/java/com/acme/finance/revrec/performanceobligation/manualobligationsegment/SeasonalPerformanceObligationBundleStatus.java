package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

/** Where a seasonal performance obligation bundle is in its life cycle. */
public enum SeasonalPerformanceObligationBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalPerformanceObligationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
