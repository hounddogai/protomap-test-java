package com.acme.finance.revrec.performanceobligation.preference;

/** Where a performance obligation preference is in its life cycle. */
public enum PerformanceObligationPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PerformanceObligationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
