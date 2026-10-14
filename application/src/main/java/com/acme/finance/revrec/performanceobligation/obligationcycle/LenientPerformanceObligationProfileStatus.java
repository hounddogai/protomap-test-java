package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** Where a lenient performance obligation profile is in its life cycle. */
public enum LenientPerformanceObligationProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LenientPerformanceObligationProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
