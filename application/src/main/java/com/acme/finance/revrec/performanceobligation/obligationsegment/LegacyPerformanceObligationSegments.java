package com.acme.finance.revrec.performanceobligation.obligationsegment;

public final class LegacyPerformanceObligationSegments {
    private LegacyPerformanceObligationSegments() {}

    /** Starts a legacy performance obligation segment in status proposed. */
    public static LegacyPerformanceObligationSegment newLegacyPerformanceObligationSegment(String code, String title) {
        return new LegacyPerformanceObligationSegment(
                code,
                title,
                "",
                0.0,
                0.0,
                0,
                "",
                "",
                0,
                0.0,
                "",
                LegacyPerformanceObligationSegmentStatus.PROPOSED);
    }
}
