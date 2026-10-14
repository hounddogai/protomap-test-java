package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public final class TieredPerformanceObligationSegments {
    private TieredPerformanceObligationSegments() {}

    /** Starts a tiered performance obligation segment in status planned. */
    public static TieredPerformanceObligationSegment newTieredPerformanceObligationSegment(String code, String name) {
        return new TieredPerformanceObligationSegment(
                code,
                name,
                "",
                0.0,
                0,
                0.0,
                0.0,
                "",
                "",
                0.0,
                "",
                TieredPerformanceObligationSegmentStatus.PLANNED);
    }
}
