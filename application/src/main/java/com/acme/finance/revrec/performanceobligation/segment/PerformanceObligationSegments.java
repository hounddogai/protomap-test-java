package com.acme.finance.revrec.performanceobligation.segment;

public final class PerformanceObligationSegments {
    private PerformanceObligationSegments() {}

    /** Starts a performance obligation segment in status new. */
    public static PerformanceObligationSegment newPerformanceObligationSegment(String code, String label) {
        return new PerformanceObligationSegment(code, label, 0.0, "", "", 0, PerformanceObligationSegmentStatus.NEW);
    }
}
